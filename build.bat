@echo off
setlocal

set SRC_DIR=db
set LIB_DIR=lib
set OUT_DIR=out
set CP=%LIB_DIR%\mysql-connector-j-8.0.32.jar;%OUT_DIR%

echo Cleaning output directory...
if exist %OUT_DIR% rmdir /s /q %OUT_DIR%
mkdir %OUT_DIR% 2>nul

echo Compiling sources...
dir /s /b %SRC_DIR%\*.java > sources.txt
javac -cp %LIB_DIR%\mysql-connector-j-8.0.32.jar -d %OUT_DIR% @sources.txt
if %ERRORLEVEL% neq 0 (
    echo Compilation FAILED.
    del sources.txt 2>nul
    exit /b 1
)
del sources.txt

echo.
echo Copying resources...
copy %SRC_DIR%\db.properties %OUT_DIR% 2>nul

echo.
echo Compilation successful!
echo.
echo To run: java -cp "%CP%" Hospital.Management.System.Login
echo.
echo Starting application...
java -cp "%CP%" Hospital.Management.System.Login

endlocal
