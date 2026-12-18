//
// github.com/screensailor 2022
//

import Lexicon
import UniformTypeIdentifiers

public enum Generator: CodeGenerator {
	
	public static let utType = UTType(filenameExtension: "kt", conformingTo: .sourceCode)!
	public static let command = "kotlin-lexicon"
	
	public static func generate(_ json: Lexicon.Graph.JSON) throws -> Data {
		Data(json.kotlin().utf8)
	}
}

private extension Lexicon.Graph.JSON {
	
	func kotlin() -> String {
		
		return """
		@file:Suppress("ClassName", "ObjectPropertyName", "RemoveRedundantBackticks")
		
		import kotlin.jvm.JvmName
		import lexicon.* // https://github.com/thousandyears/Lexicon
		
		public val `\(name)`: L_\(name) = L_\(name)("\(name)")
		
		\(classes.flatMap{ $0.kotlin(prefix: ("L", "I"), resolve: resolver()) }.joined(separator: "\n"))
		
		"""
	}
}

private extension Lexicon.Graph.JSON {
	
	/// The class a protonym names. A synonym's protonym can run through children its class inherits,
	/// such as `one.good` where `good` comes from a type of `one`; there is no class with that id,
	/// so follow the types to the class that declares it.
	func resolver() -> (Lemma.ID) -> Lemma.ID {
		let byID = Dictionary(classes.map{ ($0.id, $0) }, uniquingKeysWith: { first, _ in first })
		func resolve(_ id: Lemma.ID, _ depth: Int) -> Lemma.ID? {
			guard depth < 64 else { return nil }
			if let klass = byID[id] {
				return klass.protonym.flatMap{ resolve($0, depth + 1) } ?? id
			}
			guard let dot = id.lastIndex(of: ".") else { return nil }
			guard let parent = resolve(String(id[..<dot]), depth + 1) else { return nil }
			return member(of: parent, named: String(id[id.index(after: dot)...]), depth + 1)
		}
		func member(of id: Lemma.ID, named name: String, _ depth: Int) -> Lemma.ID? {
			guard depth < 64, let klass = byID[id] else { return nil }
			if let o = byID["\(id).\(name)"] {
				return o.protonym.flatMap{ resolve($0, depth + 1) } ?? o.id
			}
			for type in klass.type ?? [] {
				if let o = resolve(type, depth + 1).flatMap({ member(of: $0, named: name, depth + 1) }) {
					return o
				}
			}
			return nil
		}
		return { resolve($0, 0) ?? $0 }
	}
}

private extension Lexicon.Graph.Node.Class.JSON {
	
	func kotlin(prefix: (class: String, protocol: String), resolve: (Lemma.ID) -> Lemma.ID) -> [String] {
		
		guard mixin == nil else {
			return []
		}
		
		var lines: [String] = []
		let T = id.idToClassSuffix
		let (L, I) = prefix
		
		if let protonym = protonym {
			lines += "public typealias \(L)_\(T) = \(L)_\(resolve(protonym).idToClassSuffix)"
			return lines
		}
		
		lines += "public class \(L)_\(T)(id: String) : L(id), \(I)_\(T)"
		
		let supertype = supertype?
			.replacingOccurrences(of: "_", with: "__")
			.replacingOccurrences(of: ".", with: "_")
			.replacingOccurrences(of: "__&__", with: ", I_")
		
		lines += "public interface \(I)_\(T) : \(I)\(supertype.map{ "_\($0)" } ?? "")"
		
		guard hasProperties else {
			return lines
		}
		
		for child in children ?? [] {
			let S = "\(id).\(child)".idToClassSuffix
			let C = "\(L)_\(S)"
			lines += "public val \(I)_\(T).`\(child)`: \(C) get() = \(C)(\"${`__`}.\(child)\")"
			lines += "@get:JvmName(\"K_\(S)\") public val K<\(I)_\(T)>.`\(child)`: K<\(C)> get() = K(`___`.`\(child)`, `____`)"
		}
		
		for (synonym, protonym) in (synonyms?.sortedByLocalizedStandard(by: \.key) ?? []) {
			let S = "\(id).\(synonym)".idToClassSuffix
			let C = "\(L)_\(S)"
			let P = protonym.split(separator: ".").map{ "`\($0)`" }.joined(separator: ".")
			lines += "public val \(I)_\(T).`\(synonym)`: \(C) get() = \(P)"
			lines += "@get:JvmName(\"K_\(S)\") public val K<\(I)_\(T)>.`\(synonym)`: K<\(C)> get() = \(P)"
		}
		
		return lines
	}
}

private extension String {
	
	var idToClassSuffix: String {
		replacingOccurrences(of: "_", with: "__")
			.replacingOccurrences(of: ".", with: "_")
			.replacingOccurrences(of: "_&_", with: "_")
	}
}
