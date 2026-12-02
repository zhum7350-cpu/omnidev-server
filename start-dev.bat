@echo off
REM OmniDev Server - local dev startup script
REM Force UTF-8 console code page so Chinese log output is not garbled (mojibake)
chcp 65001 >nul

REM Ensure JAVA_HOME (JDK 17) is set for Maven
if "%JAVA_HOME%"=="" set "JAVA_HOME=C:\Users\biubiu2\.jdks\corretto-17.0.12"

set "MAVEN_HOME=C:\Users\biubiu2\apache-maven-3.9.9"

cd /d "%~dp0omnidev-server-app"
call "%MAVEN_HOME%\bin\mvn.cmd" spring-boot:run