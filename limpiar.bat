@echo off
echo ========================================
echo  Limpiando archivos compilados
echo ========================================
echo.

REM Eliminar directorio build
if exist "build" (
    echo Eliminando directorio build...
    rmdir /s /q build
)

REM Eliminar directorio dist
if exist "dist" (
    echo Eliminando directorio dist...
    rmdir /s /q dist
)

echo.
echo ========================================
echo  Limpieza completada!
echo ========================================
echo.
pause
