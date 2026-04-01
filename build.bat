@echo off
REM Maven compile and build script for Travel Destination API

setlocal enabledelayedexpansion

REM Set Java Home
set JAVA_HOME=C:\Program Files\Java\jdk-21

REM Set Maven Path
set MVN_HOME=C:\Users\ramis\.maven\maven-3.9.14\bin

REM Run Maven compile only (skip package due to spaces in path)
echo Compiling project...
"%MVN_HOME%\mvn.cmd" clean compile -DskipTests -Dmaven.compiler.useIncrementalCompilation=false

REM Check if compilation succeeded
if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
) else (
    echo.
    echo ================================
    echo Compilation succeeded!
    echo ================================
    echo.
    echo Compiled classes are in: target\classes
    echo.
    echo To run the application, use:
    echo mvn spring-boot:run
    echo.
    pause
    exit /b 0
)

