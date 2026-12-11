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
		
		public val \(name): L_\(name) = L_\(name)("\(name)")
		
		\(classes.flatMap{ $0.kotlin(prefix: ("L", "I")) }.joined(separator: "\n"))
		
		"""
	}
}

private extension Lexicon.Graph.Node.Class.JSON {
	
	func kotlin(prefix: (class: String, protocol: String)) -> [String] {
		
		guard mixin == nil else {
			return []
		}
		
		var lines: [String] = []
		let T = id.idToClassSuffix
		let (L, I) = prefix
		
		if let protonym = protonym {
			lines += "public typealias \(L)_\(T) = \(L)_\(protonym.idToClassSuffix)"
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
