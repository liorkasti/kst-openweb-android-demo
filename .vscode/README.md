# VS Code Configuration for Android/Kotlin Development

## Installed Extensions

All recommended extensions are already installed:

### Kotlin & Android
- ✅ `fwcd.kotlin` - Kotlin Language Support
- ✅ `mathiasfrohlich.kotlin` - Additional Kotlin support
- ✅ `vscjava.vscode-java-pack` - Java Extension Pack
- ✅ `vscjava.vscode-gradle` - Gradle for Java
- ✅ `redhat.java` - Language Support for Java

### iOS & Swift
- ✅ `swiftlang.swift-vscode` - Official Swift extension
- ✅ `llvm-vs-code-extensions.lldb-dap` - LLDB Debugger

### React Native
- ✅ `msjsdiag.vscode-react-native` - React Native Tools
- ✅ `dsznajder.es7-react-js-snippets` - ES7+ React snippets

### Other Tools
- ✅ GitLens, Error Lens, XML support, and more

## Activating Kotlin Language Server

The Kotlin language server should activate automatically when you open a `.kt` file. If it doesn't:

1. **Reload Window**: Press `Cmd+Shift+P` → Type "Reload Window"
2. **Check Output**: View → Output → Select "Kotlin" from dropdown
3. **Verify Extension**: Extensions → Search "Kotlin" → Ensure `fwcd.kotlin` is enabled

## Troubleshooting

### Kotlin Syntax Highlighting Not Working
- Close and reopen the `.kt` file
- Check file association: Bottom right corner should show "Kotlin"
- Reload VS Code window

### Gradle Not Detected
- Run: `./gradlew --refresh-dependencies` in terminal
- Check Java is installed: `java -version`
- Ensure JAVA_HOME is set

### Language Server Not Starting
- Check Output panel (View → Output → Kotlin)
- Increase trace level: Settings → `kotlin.trace.server` → `verbose`
- Check extension logs in Output panel

## Quick Commands

### Build Tasks (Cmd+Shift+B)
- Build Android Debug
- Build Android Release
- Clean Build
- Run Tests

### Terminal Commands
```bash
# Build debug APK
./gradlew assembleDebug

# Install on device
./gradlew installDebug

# Run tests
./gradlew test

# Clean build
./gradlew clean
```

## File Structure
- `extensions.json` - Recommended extensions
- `settings.json` - Workspace settings
- `launch.json` - Debug configurations
- `tasks.json` - Build tasks
