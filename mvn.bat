@echo off
REM Set the path to mvnd
set MVND_HOME=C:\Maven\maven-mvnd-1.0.2-windows-amd64\maven-mvnd-1.0.2-windows-amd64\bin

REM Add mvnd to PATH
set PATH=%MVND_HOME%;%PATH%

REM Run mvnd with arguments passed to the batch file
mvnd %*
