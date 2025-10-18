@echo off
echo ========================================
echo  Compilando Calculadora de Derivadas
echo ========================================
echo.

REM Crear directorio de build si no existe
if not exist "build\classes" mkdir "build\classes"

REM Compilar el proyecto
echo Compilando archivos Java...
javac -d build/classes -sourcepath src src/calculadora/Main.java src/calculadora/ui/InterfazCalculadora.java src/calculadora/logic/Derivada.java src/calculadora/logic/Integral.java src/calculadora/model/OperacionMatematica.java src/calculadora/utils/AnalizadorMatematico.java

if %errorlevel% neq 0 (
    echo.
    echo ERROR: La compilacion fallo
    pause
    exit /b 1
)

echo.
echo Compilacion exitosa!
echo Los archivos .class estan en: build\classes
echo.

REM Crear directorio dist si no existe
if not exist "dist" mkdir "dist"

REM Crear JAR
echo Creando archivo JAR...
jar cvfm dist/CalculadoraDerivadasIntegrales.jar manifest.mf -C build/classes .

if %errorlevel% neq 0 (
    echo.
    echo ERROR: No se pudo crear el JAR
    echo Asegurate de que el comando 'jar' este en el PATH
    echo.
    echo Puedes ejecutar directamente con:
    echo java -cp build/classes calculadora.Main
    pause
    exit /b 1
)

echo.
echo ========================================
echo  Compilacion completada exitosamente!
echo ========================================
echo JAR creado en: dist\CalculadoraDerivadasIntegrales.jar
echo.
pause
