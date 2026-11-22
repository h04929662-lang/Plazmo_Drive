# iniciar.ps1 - compila y arranca Plazmo Drive en http://localhost:8081
Set-Location $PSScriptRoot

Write-Host "Cerrando instancias anteriores..." -ForegroundColor Yellow
Get-Process java -ErrorAction SilentlyContinue | Stop-Process -Force

Write-Host "Compilando..." -ForegroundColor Yellow
mvn clean package -DskipTests
if ($LASTEXITCODE -ne 0) { Write-Host "Fallo la compilacion" -ForegroundColor Red; exit 1 }

Write-Host "Arrancando Payara en otra ventana..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList '-NoExit','-Command',"Set-Location '$PSScriptRoot'; java -jar payara-micro.jar --deploy target\plazmodrive.war --port 8081"

$ok = $false
for ($i = 1; $i -le 30; $i++) {
    Start-Sleep -Seconds 3
    try {
        $r = Invoke-WebRequest -Uri "http://127.0.0.1:8081/plazmodrive/api/vehiculos" -UseBasicParsing
        if ($r.StatusCode -eq 200) { $ok = $true; break }
    } catch { Write-Host "Esperando a Payara... ($($i*3)s)" }
}

if ($ok) { Write-Host "API OK: http://localhost:8081/plazmodrive" -ForegroundColor Green }
else { Write-Host "La API no respondio en 90s, revisa la ventana de Payara" -ForegroundColor Red }