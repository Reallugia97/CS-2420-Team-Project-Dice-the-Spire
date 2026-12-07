# Dice the Spire

A dice-rolling roguelike inspired by Slay the Spire: travel the map, fight enemies, gain upgrades, and defeat the final boss.

## Download and Play

Get the latest version from the [Releases page](https://github.com/Reallugia97/CS-2420-Team-Project-Dice-the-Spire/releases) and download the file for your system.

### Windows

1. Download `DiceTheSpire-windows-x64.zip`.
2. Right-click the zip and choose **Extract All**. Don't run the game from inside the zip.
3. Open the extracted `DiceTheSpire` folder and double-click `DiceTheSpire.exe`.

If Windows shows a "Windows protected your PC" warning, click **More info**, then **Run anyway**. This might appear because the game isn't code-signed.

### Linux

1. Download `DiceTheSpire-linux-x64.tar.gz`.
2. Extract it by right-clicking and choosing **Extract Here**, or from a terminal:
   ```bash
   tar -xzf DiceTheSpire-linux-x64.tar.gz
   ```
3. Run the game:
   ```bash
   ./DiceTheSpire/bin/DiceTheSpire
   ```

If you get "Permission denied", run `chmod +x DiceTheSpire/bin/DiceTheSpire` and try again. Some file managers open the launcher in a text editor instead of running it, so starting it from a terminal as above is the most reliable way.

### Mac

1. Download the file that matches your Mac:
   * `DiceTheSpire-mac-arm64.zip` for Apple Silicon (M1 or newer)
   * `DiceTheSpire-mac-x64.zip` for Intel Macs

   Not sure which you have? Click the Apple menu, then **About This Mac**. "Chip: Apple M..." means Apple Silicon, and "Processor: Intel" means Intel.
2. Double-click the zip to extract it. You should get `DiceTheSpire.app`.
3. Drag `DiceTheSpire.app` into your **Applications** folder (optional, but tidy).
4. The first time you open it, **right-click** the app and choose **Open**, then click **Open** again in the dialog. macOS blocks unsigned apps from a plain double-click, and you only need to do this once.

If macOS says the app is "damaged and can't be opened", open Terminal and run the command below (adjust the path if you put the app somewhere else), then open it again:

```bash
xattr -dr com.apple.quarantine /Applications/DiceTheSpire.app
```

### Troubleshooting

* **Nothing happens when I launch it:** run it from a terminal (Command Prompt on Windows, a terminal on Linux or Mac) to see the error message, and open an issue with the text.

## Running from Source

### Prerequisites

* [Git](https://git-scm.com/)
* JDK 22 or newer
* The JavaFX SDK, set up as a library in Eclipse
* `algs4.jar` on the build path (included in `lib/`)

### Installation

1. **Clone the repository: (If you don't already have the zip file)**
   ```cmd
   git clone https://github.com/Reallugia97/CS-2420-Team-Project-Dice-the-Spire.git
   ```
2. **Enter username and password token (if required)**

### Running the Application

1. **Import files into Eclipse:**
   * File -> Import -> General -> Existing Projects into Workspace.
   * Select the zip file or root directory of cloned repo.

2. **Navigate to the src folder**

3. **Navigate to application package**

4. **Run Main.java**
