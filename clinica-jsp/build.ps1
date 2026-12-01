# Compila el proyecto JSP y lo despliega en el Tomcat de XAMPP.
# Uso:  powershell -ExecutionPolicy Bypass -File .\build.ps1
param(
    [switch]$NoRestart
)

$ErrorActionPreference = "Stop"

$proyecto = $PSScriptRoot
$tomcat   = "C:\xampp\tomcat"
$jdk      = "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot"

if (-not (Test-Path $jdk)) {
    throw "No se encontro el JDK 21 en: $jdk"
}

$env:JAVA_HOME = $jdk
$javac   = Join-Path $jdk "bin\javac.exe"
$classes = Join-Path $proyecto "web\WEB-INF\classes"
$destino = Join-Path $tomcat "webapps\clinica"

Write-Host "1/4 Compilando Java..." -ForegroundColor Cyan
if (Test-Path $classes) { Remove-Item $classes -Recurse -Force }
New-Item -ItemType Directory -Force -Path $classes | Out-Null

$archivos = Get-ChildItem (Join-Path $proyecto "src") -Recurse -Filter *.java |
            ForEach-Object { $_.FullName }

& $javac -encoding UTF-8 --release 17 `
    -cp (Join-Path $tomcat "lib\servlet-api.jar") `
    -d $classes @archivos

if ($LASTEXITCODE -ne 0) {
    throw "Error de compilacion. Revisa los mensajes de arriba."
}

Write-Host "2/4 Deteniendo Tomcat..." -ForegroundColor Cyan
if (-not $NoRestart) {
    Get-CimInstance Win32_Process -Filter "Name='java.exe'" |
        Where-Object { $_.CommandLine -like "*xampp\tomcat*" } |
        ForEach-Object { Stop-Process -Id $_.ProcessId -Force -ErrorAction SilentlyContinue }
    Start-Sleep -Seconds 2
}

Write-Host "3/4 Copiando a webapps..." -ForegroundColor Cyan
if (Test-Path $destino) { Remove-Item $destino -Recurse -Force }
New-Item -ItemType Directory -Force -Path $destino | Out-Null
Copy-Item -Path (Join-Path $proyecto "web\*") -Destination $destino -Recurse -Force

Write-Host "4/4 Iniciando Tomcat..." -ForegroundColor Cyan
Start-Process -FilePath (Join-Path $tomcat "bin\startup.bat") `
    -WorkingDirectory (Join-Path $tomcat "bin") -WindowStyle Hidden
Start-Sleep -Seconds 8

Write-Host ""
Write-Host "Listo. Abre: http://localhost:8080/clinica/" -ForegroundColor Green
Write-Host "Si no responde, revisa: $tomcat\logs\catalina.$(Get-Date -Format 'yyyy-MM-dd').log" -ForegroundColor Yellow
