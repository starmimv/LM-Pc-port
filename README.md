==============================================================================
 LOST MINER PC PORT  -  Build "parche beta V0.0.7"
 Complete guide (English)
==============================================================================
everyone must use their own Lost Miner APK / XAPK. Lost Miner
belongs to Caffetteria Dev. If you like it, support the original creator by
buying it on Google Play.

------------------------------------------------------------------------------
 1. WHAT IT IS FOR
------------------------------------------------------------------------------
A way to play Lost Miner (Android, Minecraft-like side-view game) on a PC with
keyboard, mouse or gamepad, without an Android emulator. The APK is converted
ONCE, then you play directly with LM.exe.

Features:
  - Gamepad support (Xbox, PlayStation, Switch): menus, world, right-stick
    pointer, crafting with the top face button.
  - No Google Play Games, no ads, everything unlocked (premium included).
    Roulette and "lucky" work without ads.
  - Fullscreen, windowed, resolution, FPS cap, image filter.
  - Four languages: English, Spanish, Portuguese and Russian.
  - "mods" folder and an updater for newer APK versions.

------------------------------------------------------------------------------
 2. REQUIREMENTS (ESTIMATED values, not measured on every machine)
------------------------------------------------------------------------------
Recommended minimum:
  - Windows 10 (64-bit) or Windows 11.
  - 2-core CPU (tested on an Intel Celeron N4020).
  - 4 GB RAM (the game uses up to 1 GB; 8 GB is comfortable).
  - Graphics with OpenGL 2.1 or newer (tested on integrated Intel UHD 600).
  - About 600 MB of free disk space (program + converted game).
  - A Lost Miner APK or XAPK file (tested with version 1.5.5; version 1.6.4
    may need adjustments).
Java does not need to be installed: it is bundled in the folder.
Internet: only to download the APK. The game does not need it.

------------------------------------------------------------------------------
 3. AVAILABLE LANGUAGES
------------------------------------------------------------------------------
  English, Spanish, Portuguese and Russian (the ones in the original game).
Choose it in LM-Config.exe > Game tab > "Game language":
  - Automatic: uses your PC language (falls back to English if it is not
    es/pt/ru).
  - English / Spanish / Portuguese / Russian: forces that language.
  - Whatever the game saved: respects changes made inside the game.
The change applies the next time you open the game.
This guide is also available in Spanish: LEEME_ES.txt

------------------------------------------------------------------------------
 4. FOLDER CONTENTS
------------------------------------------------------------------------------
  Lost-miner\
    LM.exe            The game.
    LM-Launcher.exe   Converts the APK/XAPK (first time).
    game-updates.exe  Loads a NEW APK/XAPK version without losing anything.
    LM-Config.exe     Controls, screen, graphics, FPS, language, mods.
    game-archives\    The converted game and your saves ("saves" folder).
    mods\             Modifications (see section 8).
  (The "app" and "runtime" folders are hidden: they are internal, keep them.)

------------------------------------------------------------------------------
 5. GETTING STARTED (quick tutorial)
------------------------------------------------------------------------------
 1) Extract the "Lost-miner" folder anywhere (a short path such as
    C:\Games\Lost-miner is best). Do not run it from inside the zip.
 2) Open LM.exe. If no converted game exists yet, LM-Launcher.exe opens
    automatically.
 3) Drag your .apk or .xapk file onto the window, or click to pick it.
 4) Wait for the loading screen: "Decompiling APK", "Starting compilation",
    "Starting the game". This happens only ONCE.
 5) From then on, open LM.exe and play. You no longer need the APK.

------------------------------------------------------------------------------
 6. DEFAULT CONTROLS (change them in LM-Config.exe)
------------------------------------------------------------------------------
KEYBOARD
  Move ................. A D / left-right arrows
  Up / down ............ W S / up-down arrows
  Action / mine (A) .... Left Shift (or Left Ctrl)
  Jump (B) ............. Space bar
  Inventory/crafting ... E
  Back / pause ......... ESC
  Fullscreen ........... F11
  Hide touch buttons ... F9
  Controls menu (in game) ... F1 or F10
  In menus: Enter = A; WASD/arrows move the selection.

GAMEPAD (Xbox / PlayStation / Switch)
  D-pad or left stick ........... move / pick menu buttons
  A / Cross (bottom button) ..... accept / action
  B / Circle (right button) ..... jump / back
  Y / Triangle / Switch X ....... open inventory and crafting (top button)
  START ......................... pause
  SELECT ........................ select buttons manually inside the world
  Right stick ................... move the pointer
  R2 or stick click ............. click (place blocks, tap buttons)
  A also clicks when the pointer is visible.
  SELECT + START together ....... open the controls menu

------------------------------------------------------------------------------
 7. LM-CONFIG.EXE (settings without opening the game)
------------------------------------------------------------------------------
  Screen    : window size, fullscreen, mode (fit / integer / stretch), filter
              (smooth / pixelated), internal resolution, VSync, max FPS.
  Sound     : on/off and volume.
  Keyboard  : click a button and press the new key.
  Joystick  : buttons, deadzone, stick as D-pad, pointer speed, icons
              (Xbox / PlayStation / Switch), pointer style with preview.
  Game      : language, coins per video (roulette 10, lucky 1 by default),
              premium, extra options.
  Mods      : hide touch controls, etc.
Buttons: Save / Save and play / Close / Restore controls.
Settings are stored in a hidden "config" folder (ajustes.txt and
controles.txt); you can edit them with Notepad.

------------------------------------------------------------------------------
 8. MODS AND CUSTOM POINTERS
------------------------------------------------------------------------------
  - mods\ : folder for adding new content (in development).
  - Pointers: drop a .png into the pointers folder (app\core\punteros) and
    pick it in LM-Config > Joystick > Pointer style.

------------------------------------------------------------------------------
 9. UPDATING THE GAME TO A NEW VERSION
------------------------------------------------------------------------------
 1) Download the new APK or XAPK (for example from APKPure).
 2) Open game-updates.exe and choose the file.
 3) Your saves, settings and mods are kept. The old version stays in
    "game-archives-anterior" (delete it once you confirm everything works).
 4) The fixes in this port were made on version 1.5.5; newer versions may have
    problems. If so, report it with registro.log.
To convert the same APK again: LM-Launcher.exe.

------------------------------------------------------------------------------
 10. COMMON PROBLEMS
------------------------------------------------------------------------------
  - Windows Defender / SmartScreen warning: the program is new and unsigned.
    Click "More info" > "Run anyway", or add the Lost-miner folder to the
    exclusions in Windows Security.
  - Gamepad does not respond: try it in Xbox/XInput mode. In registro.log look
    for the line starting with [joystick].
  - Pointer not visible: LM-Config > Joystick > change the pointer style.
  - Game stays in the background after closing: the exit is forced after 10 s.
  - Something fails: send registro.log (game), registro-config.log,
    registro-launcher.log or registro-updates.log, depending on the program.
  - Your saves are in game-archives\saves: back that folder up.

------------------------------------------------------------------------------
 11. FOR WHOEVER BUILDS THE .EXE FILES (once)
------------------------------------------------------------------------------
  Option A (GitHub, nothing to install): upload the project to a private
  repository, Actions tab > "Armar Lost-miner (Windows)" > Run workflow, and
  download the zip from Artifacts.
  Option B (your PC): install Java 21 JDK (Temurin) with "Add to PATH" and run
  empaquetar.bat. The folder ends up in build\dist\Lost-miner.
  Players only get the Lost-miner folder; they never run a .bat.

==============================================================================
 Status: beta. Tested so far on Windows with Intel UHD 600 and a PS4 gamepad.
 Bugs may appear: report them and they will be fixed.
==============================================================================
