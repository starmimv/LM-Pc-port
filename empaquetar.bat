@echo off
chcp 65001 >nul
setlocal
cd /d "%~dp0"
set NOMBRE=Lost-miner
echo ==============================================
echo  Armando LM.exe y LM-Config.exe
echo  Carpeta final: build\dist\%NOMBRE%
echo ==============================================
where jpackage >nul 2>nul || (echo ERROR: no encuentro jpackage. Hace falta un JDK 17 o mas nuevo con JAVA_HOME configurado. & if not defined CI pause & exit /b 1)
where jlink >nul 2>nul || (echo ERROR: no encuentro jlink ^(JDK incompleto^). & if not defined CI pause & exit /b 1)

call gradlew.bat installDist --no-daemon || (echo ERROR al compilar. & if not defined CI pause & exit /b 1)

if exist build\runtime rd /s /q build\runtime
if exist build\dist rd /s /q build\dist

echo Creando Java propio para el juego...
jlink --add-modules ALL-MODULE-PATH --strip-debug --no-man-pages --no-header-files --compress=2 --output build\runtime || (echo ERROR en jlink. & if not defined CI pause & exit /b 1)

echo Creando los .exe...
jpackage --type app-image --name LM --input build\install\lostminer-pc\lib --main-jar lostminer-pc.jar --main-class desktop.Main --runtime-image build\runtime --icon icono.ico --java-options "-Xmx1g" --add-launcher LM-Config=lm-config.properties --add-launcher LM-Launcher=lm-launcher.properties --add-launcher game-updates=game-updates.properties --dest build\dist || (echo ERROR en jpackage. & if not defined CI pause & exit /b 1)

ren build\dist\LM "%NOMBRE%"
set OUT=build\dist\%NOMBRE%
mkdir "%OUT%\app\core" "%OUT%\game-archives" "%OUT%\mods"
xcopy /e /i /y tools "%OUT%\app\core\tools" >nul
xcopy /e /i /y patches "%OUT%\app\core\patches" >nul
xcopy /e /i /y glifos "%OUT%\app\core\glifos" >nul
xcopy /e /i /y punteros "%OUT%\app\core\punteros" >nul
if exist "%OUT%\app\core\patches\src_fuente" rd /s /q "%OUT%\app\core\patches\src_fuente"
copy /y LEEME.txt "%OUT%\app\core\LEEME.txt" >nul
rem Dejar la carpeta limpia: solo se ven LM.exe, LM-Config.exe, game-archives y mods
attrib +h +s "%OUT%\app" /d
attrib +h +s "%OUT%\runtime" /d

rem Firma opcional: definí FIRMA_CMD antes, por ejemplo:
rem   set FIRMA_CMD=signtool sign /fd SHA256 /tr http://timestamp.acs.microsoft.com /td SHA256 /dlib Azure.CodeSigning.Dlib.dll /dmdf metadata.json
if defined FIRMA_CMD (%FIRMA_CMD% "%OUT%\LM.exe" & %FIRMA_CMD% "%OUT%\LM-Config.exe")

echo.
echo LISTO: %CD%\%OUT%
echo  LM.exe         = el juego (la primera vez te pide el APK y lo convierte a game-archives)
echo  LM-Config.exe  = configuracion (controles, pantalla, FPS, sonido, mods)
echo Copia la carpeta Lost-miner entera. Los .exe sin firmar pueden mostrar el aviso de SmartScreen.
if not defined CI pause
