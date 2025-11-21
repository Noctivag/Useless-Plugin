# Building UselessPlugin

## Prerequisites

1. **Java Development Kit (JDK) 21+**
   - Download from [Adoptium](https://adoptium.net/) or [Oracle](https://www.oracle.com/java/technologies/downloads/)
   - Add to PATH

2. **Apache Maven**
   - Download from [maven.apache.org](https://maven.apache.org/download.cgi)
   - Extract and add `bin` folder to PATH
   - Verify with: `mvn -version`

## Building Steps

### Option 1: Maven (Recommended)

```bash
# Navigate to project directory
cd C:\Users\Shadow\Documents\GitHub\Useless-Plugin

# Clean and build
mvn clean package

# Find the JAR in target/ folder
# Output: target/useless-plugin-1.0-SNAPSHOT.jar
```

### Option 2: IDE

#### IntelliJ IDEA
1. Open project folder
2. Wait for Maven to import dependencies
3. Right-click `pom.xml` → Maven → Reload Project
4. Maven panel (right side) → Lifecycle → package (double-click)
5. JAR will be in `target/` folder

#### Eclipse
1. File → Import → Maven → Existing Maven Projects
2. Select project folder
3. Right-click project → Run As → Maven Build
4. Goals: `clean package`
5. JAR will be in `target/` folder

#### VS Code
1. Install "Extension Pack for Java"
2. Install "Maven for Java"
3. Open Command Palette (Ctrl+Shift+P)
4. Run: "Maven: Execute commands..." → "package"

## Testing

1. Copy JAR to your Paper/Spigot server's `plugins/` folder
2. Start/restart server
3. Check `logs/latest.log` for "UselessPlugin has been enabled!"
4. Test with `/uselessitems` command

## Troubleshooting

### "mvn" not recognized
- Maven is not installed or not in PATH
- Windows: Add Maven's `bin` folder to System Environment Variables
- Verify: `mvn --version`

### Java version error
- Plugin requires Java 21+
- Check: `java -version`
- Update JDK if needed

### Paper API not found
- Maven will download automatically on first build
- Check internet connection
- Delete `.m2/repository` folder and retry

### Build fails
- Run `mvn clean` first
- Delete `target/` folder manually
- Check `pom.xml` for errors
- Ensure Java 21+ is active: `mvn -version`

## Manual Compilation (Without Maven)

If Maven is unavailable:

1. Download Paper API JAR manually from [papermc.io](https://papermc.io/)
2. Create `lib/` folder and place Paper API there
3. Compile:
```bash
javac -cp "lib/*" -d target/classes src/main/java/com/shadow/useless/**/*.java
```
4. Copy resources:
```bash
xcopy /E /I src\main\resources target\classes
```
5. Create JAR:
```bash
cd target/classes
jar cvf useless-plugin-1.0-SNAPSHOT.jar .
```

## Development

### Hot Reload
Use a plugin like [PlugMan](https://www.spigotmc.org/resources/plugman.88135/) for quick testing without server restart.

### Debug Mode
Add to `config.yml`:
```yaml
debug: true
```
(Feature not yet implemented, but ready for expansion)
