@_exported import Hope
@_exported import Lexicon
@_exported import KotlinLexicon

final class KotlinLexicon™: Hopes {
	
	/// The `Resources/*.kt` files are also compiled and tested by the Kotlin runtime in `Kotlin/`.
	func test_generator() async throws {
		for name in ["test", "object"] {
			var json = try await name.taskpaper().lexicon().json()
			json.date = Date(timeIntervalSinceReferenceDate: 0)
			
			let code = try Generator.generate(json).string()
			
			try hope(code) == "\(name).kt".file().string()
		}
	}
}
