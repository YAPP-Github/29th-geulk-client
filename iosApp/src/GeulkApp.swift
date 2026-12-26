import SwiftUI
import KotlinModules

@main struct GeulkApp: App {
  var body: some Scene {
    WindowGroup {
      ContentView()
        .frame(maxWidth: .infinity, maxHeight: .infinity)
        .ignoresSafeArea()
    }
  }
}

private struct ContentView: UIViewControllerRepresentable {
  func makeUIViewController(context _: Context) -> some UIViewController {
    ViewControllerKt.makeViewController()
  }

  func updateUIViewController(_: UIViewControllerType, context _: Context) {}
}