@echo off
setlocal
cd /d "%~dp0"

echo === Find Java 21 ===
set "JDK21="

rem 1) JAVA_HOME hien tai neu da la Java 21
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" (
    "%JAVA_HOME%\bin\java.exe" -version 2>&1 | findstr /R /C:"version .21\." >nul && set "JDK21=%JAVA_HOME%"
)

rem 2) Quet cac cho hay cai JDK (IntelliJ .jdks, Oracle, Adoptium, Microsoft, Zulu, Liberica, Corretto)
if not defined JDK21 for /d %%D in (
    "%USERPROFILE%\.jdks\*-21*"
    "C:\Program Files\Java\jdk-21*"
    "C:\Program Files\Eclipse Adoptium\jdk-21*"
    "C:\Program Files\Microsoft\jdk-21*"
    "C:\Program Files\Zulu\zulu-21*"
    "C:\Program Files\BellSoft\LibericaJDK-21*"
    "C:\Program Files\Amazon Corretto\jdk21*"
) do if exist "%%~D\bin\java.exe" set "JDK21=%%~D"

if defined JDK21 goto :found

echo Khong thay JDK 21, dang cai Temurin 21 bang winget...
winget install -e --id EclipseAdoptium.Temurin.21.JDK --accept-package-agreements --accept-source-agreements
for /d %%D in ("C:\Program Files\Eclipse Adoptium\jdk-21*") do set "JDK21=%%~D"
if defined JDK21 goto :found
echo Cai xong nhung chua thay JDK. Mo lai cmd roi chay lai file nay.
pause
exit /b 1

:found
set "JAVA_HOME=%JDK21%"
set "PATH=%JAVA_HOME%\bin;%PATH%"
echo Dung Java: %JAVA_HOME%
java -version
echo.

echo === Tai lai gradle-wrapper.jar ===
if not exist "gradle\wrapper" mkdir "gradle\wrapper"
powershell -NoProfile -ExecutionPolicy Bypass -Command "[Net.ServicePointManager]::SecurityProtocol=[Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -UseBasicParsing 'https://raw.githubusercontent.com/gradle/gradle/v8.14.3/gradle/wrapper/gradle-wrapper.jar' -OutFile 'gradle\wrapper\gradle-wrapper.jar'"
if errorlevel 1 (
    echo Tai that bai, check mang roi chay lai.
    pause
    exit /b 1
)

echo === Chay client ===
call gradlew.bat runClient
pause
