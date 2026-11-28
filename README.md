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


-----------------------------IN SPANISH---------------------------------------

==============================================================================
 LOST MINER PC PORT  -  Compilacion parche beta V0.0.7
 Guia completa (Espanol)
==============================================================================

AVISO: proyecto NO oficial, hecho solo para uso personal. No se distribuye el
juego: cada persona tiene que usar su propio APK / XAPK de Lost Miner. Lost
Miner es de Caffetteria Dev. Si te gusta el juego, apoya al creador original
comprandolo en Google Play.

------------------------------------------------------------------------------
 1. PARA QUE SIRVE
------------------------------------------------------------------------------
Es una forma de jugar Lost Miner (Android, estilo Minecraft 2D/2.5D) en la PC,
con teclado, mouse o mando, sin emulador de Android. El APK se convierte UNA
SOLA VEZ y despues se juega directo con LM.exe.

Incluye:
  - Soporte de mando (Xbox, PlayStation, Switch): menus, mundo, puntero con la
    palanca derecha, crafteo con el boton superior.
  - Sin Google Play Games, sin publicidad, sin anuncios obligatorios, todo
    desbloqueado (premium incluido). Ruleta y "lucky" disponibles.
  - Pantalla completa, ventana, resolucion, FPS maximo, filtro de imagen.
  - Cuatro idiomas: ingles, espanol, portugues y ruso.
  - Carpeta "mods" y programa de actualizacion para versiones nuevas del APK.

------------------------------------------------------------------------------
 2. REQUISITOS (valores ESTIMADOS, no medidos en todos los equipos)
------------------------------------------------------------------------------
Minimos recomendados:
  - Windows 10 (64 bits) o Windows 11.
  - Procesador de 2 nucleos (probado en un Intel Celeron N4020).
  - 4 GB de RAM (el juego pide hasta 1 GB; con 8 GB va comodo).
  - Grafica con OpenGL 2.1 o superior (probado en Intel UHD 600, integrada).
  - Unos 600 MB libres en disco (programa + juego convertido).
  - Un archivo APK o XAPK de Lost Miner (se probo con la version 1.5.5; la
    1.6.4 puede necesitar ajustes).
No hace falta tener Java instalado: viene incluido dentro de la carpeta.
Internet: solo para descargar el APK. El juego no lo necesita.

------------------------------------------------------------------------------
 3. IDIOMAS DISPONIBLES
------------------------------------------------------------------------------
  Ingles, Espanol, Portugues y Ruso (los que trae el juego original).
Se elige en LM-Config.exe > pestana Juego > "Idioma del juego":
  - Automatico: usa el idioma de tu PC (si no es es/pt/ru, usa ingles).
  - Ingles / Espanol / Portugues / Ruso: lo fuerza.
  - El que guarde el juego: respeta lo que cambies dentro del juego.
El cambio se aplica la proxima vez que abras el juego.
Esta guia tambien esta en ingles: README_EN.txt

------------------------------------------------------------------------------
 4. CONTENIDO DE LA CARPETA
------------------------------------------------------------------------------
  Lost-miner\
    LM.exe            El juego.
    LM-Launcher.exe   Convierte el APK/XAPK (la primera vez).
    game-updates.exe  Carga una version NUEVA del APK/XAPK sin perder nada.
    LM-Config.exe     Controles, pantalla, graficos, FPS, idioma, mods.
    game-archives\    El juego ya convertido y tus partidas (carpeta "saves").
    mods\             Modificaciones (ver seccion 8).
  (Las carpetas "app" y "runtime" van ocultas: son internas, no las borres.)

------------------------------------------------------------------------------
 5. PRIMEROS PASOS (tutorial rapido)
------------------------------------------------------------------------------
 1) Descomprime la carpeta "Lost-miner" donde quieras (mejor en una ruta
    corta, por ejemplo C:\Juegos\Lost-miner). No la dejes dentro del zip.
 2) Abri LM.exe. Si todavia no hay juego convertido, se abre solo
    LM-Launcher.exe.
 3) Arrastra tu archivo .apk o .xapk a la ventana, o haz clic para elegirlo.
 4) Espera la pantalla de carga: "Decompilando APK", "Comenzando compilacion",
    "Iniciando el juego". Esto se hace UNA sola vez.
 5) Desde ahi, abri LM.exe y a jugar. Ya no necesitas el APK.

------------------------------------------------------------------------------
 6. CONTROLES POR DEFECTO (se cambian en LM-Config.exe)
------------------------------------------------------------------------------
TECLADO
  Mover ................ A D / flechas izq-der
  Subir / bajar ........ W S / flechas arriba-abajo
  Accion / minar (A) ... Shift izquierdo (o Ctrl izquierdo)
  Saltar (B) ........... Barra espaciadora
  Inventario/crafteo ... E
  Atras / pausa ........ ESC
  Pantalla completa .... F11
  Ocultar botones tactiles ... F9
  Menu de controles (en el juego) ... F1 o F10
  En los menus: Enter = A; WASD/flechas mueven la seleccion.

MANDO (Xbox / PlayStation / Switch)
  Cruceta o palanca izquierda ... mover / elegir botones del menu
  A / X / B (boton de abajo) .... aceptar / accion
  B / O (boton derecho) ......... saltar / volver
  Y / Triangulo / X de Switch ... abrir inventario y crafteo (boton de arriba)
  START ......................... pausa
  SELECT ........................ seleccionar botones a mano dentro del mundo
  Palanca derecha ............... mover el puntero
  R2 o clic de la palanca ....... clic (poner bloques, tocar botones)
  A tambien hace clic si el puntero esta visible.
  SELECT + START juntos ......... abrir el menu de controles

------------------------------------------------------------------------------
 7. LM-CONFIG.EXE (configuracion sin abrir el juego)
------------------------------------------------------------------------------
  Pantalla  : tamano de ventana, pantalla completa, modo (ajustar / entero /
              estirar), filtro (suave / pixelado), resolucion interna,
              VSync, FPS maximos.
  Sonido    : activar y volumen.
  Teclado   : clic en un boton y presiona la tecla nueva.
  Joystick  : botones, zona muerta, palanca como cruceta, velocidad del
              puntero, iconos (Xbox / PlayStation / Switch), estilo del
              puntero con vista previa.
  Juego     : idioma, monedas por video (ruleta 10, lucky 1 por defecto),
              premium, ajustes extra.
  Mods      : ocultar controles tactiles, etc.
Botones: Guardar / Guardar y jugar / Cerrar / Restaurar controles.
Los ajustes se guardan en una carpeta oculta "config" (ajustes.txt y
controles.txt); se pueden editar con el Bloc de notas.

------------------------------------------------------------------------------
 8. MODS Y PUNTEROS PROPIOS
------------------------------------------------------------------------------
  - mods\ : carpeta para agregar contenido nuevo (en desarrollo).
  - Punteros: pon un .png en la carpeta de punteros (app\core\punteros) y
    elegilo en LM-Config > Joystick > Estilo del puntero.

------------------------------------------------------------------------------
 9. ACTUALIZAR EL JUEGO A UNA VERSION NUEVA
------------------------------------------------------------------------------
 1) Descarga el APK o XAPK nuevo (por ejemplo de APKPure).
 2) Abri game-updates.exe y elegi el archivo.
 3) Se conservan tus partidas, ajustes y mods. La version vieja queda en
    "game-archives-anterior" (borrala cuando confirmes que anda).
 4) Los arreglos de este port estan hechos sobre la version 1.5.5; con
    versiones nuevas puede haber fallas. Si pasa, avisa con registro.log.
Para volver a convertir el mismo APK: LM-Launcher.exe.

------------------------------------------------------------------------------
 10. PROBLEMAS FRECUENTES
------------------------------------------------------------------------------
  - Aviso de Windows Defender / SmartScreen: el programa es nuevo y no esta
    firmado. Toca "Mas informacion" > "Ejecutar de todas formas", o agrega la
    carpeta Lost-miner a las exclusiones de Seguridad de Windows.
  - El mando no responde: probalo en modo Xbox/XInput. En registro.log busca
    la linea que empieza con [joystick].
  - No se ve el puntero: LM-Config > Joystick > cambia el estilo de puntero.
  - El juego queda en segundo plano al cerrar: se fuerza el cierre a los 10 s.
  - Algo falla: manda los archivos registro.log (juego), registro-config.log,
    registro-launcher.log o registro-updates.log, segun el programa.
  - Las partidas estan en game-archives\saves: hace copia de esa carpeta.

------------------------------------------------------------------------------
 11. PARA QUIEN ARMA LOS .EXE (una sola vez)
------------------------------------------------------------------------------
  Opcion A (GitHub, sin instalar nada): subi el proyecto a un repositorio
  privado, pestana Actions > "Armar Lost-miner (Windows)" > Run workflow, y
  descarga el zip desde Artifacts.
  Opcion B (tu PC): instala Java 21 JDK (Temurin) con "Add to PATH" y abri
  empaquetar.bat. La carpeta queda en build\dist\Lost-miner.
  Quien juega solo recibe la carpeta Lost-miner; nunca ejecuta un .bat.

==============================================================================
 Estado: version beta. Probado hasta ahora en Windows con Intel UHD 600 y un
 mando PS4. Pueden aparecer errores: avisa y se corrigen.
==============================================================================
