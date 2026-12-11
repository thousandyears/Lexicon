@_exported import Hope
@_exported import Lexicon
@_exported import KotlinLexicon

final class KotlinLexicon™: Hopes {
	
	/// `Resources/test.kt` is also compiled and tested by the Kotlin runtime in `Kotlin/`.
	func test_generator() async throws {
		
		var json = try await "test".taskpaper().lexicon().json()
		json.date = Date(timeIntervalSinceReferenceDate: 0)
		
		let code = try Generator.generate(json).string()
		
		try hope(code) == "test.kt".file().string()
	}
}
