@echo off
echo ========================================
echo  Ejecutando Calculadora de Derivadas
echo ========================================
echo.

REM Verificar si existe el JAR
if exist "dist\CalculadoraDerivadasIntegrales.jar" (
    echo Ejecutando desde JAR...
    java -jar dist\CalculadoraDerivadasIntegrales.jar
) else if exist "build\classes\calculadora\Main.class" (
    echo Ejecutando desde clases compiladas...
    java -cp build\classes calculadora.Main
) else (
    echo.
    echo ERROR: El proyecto no esta compilado
    echo Por favor ejecuta compilar.bat primero
    echo.
    pause
    exit /b 1
)
