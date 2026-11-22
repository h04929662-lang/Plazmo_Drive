# servir-frontend.ps1 - sirve el frontend en http://localhost:5500 (sin Python ni Node)
$root = (Resolve-Path $PSScriptRoot).Path

try {
    Invoke-WebRequest -Uri "http://127.0.0.1:8081/plazmodrive/api/vehiculos" -UseBasicParsing | Out-Null
    Write-Host "Backend OK en el 8081" -ForegroundColor Green
} catch {
    Write-Host "El backend NO responde. Ejecuta primero backend\iniciar.ps1" -ForegroundColor Red
    exit 1
}

$mime = @{
    '.html' = 'text/html; charset=utf-8'
    '.css'  = 'text/css; charset=utf-8'
    '.js'   = 'application/javascript; charset=utf-8'
    '.json' = 'application/json; charset=utf-8'
    '.jpg'  = 'image/jpeg'
    '.jpeg' = 'image/jpeg'
    '.png'  = 'image/png'
    '.svg'  = 'image/svg+xml'
    '.ico'  = 'image/x-icon'
}

$listener = New-Object System.Net.HttpListener
$listener.Prefixes.Add("http://localhost:5500/")
$listener.Start()
Write-Host "Frontend en http://localhost:5500 (cierra esta ventana para detener)" -ForegroundColor Green
Start-Process "http://localhost:5500/login.html"

try {
    while ($listener.IsListening) {
        $ctx = $listener.GetContext()
        $ruta = [Uri]::UnescapeDataString($ctx.Request.Url.LocalPath).TrimStart('/')
        if ($ruta -eq '') { $ruta = 'login.html' }
        $archivo = [System.IO.Path]::GetFullPath((Join-Path $root $ruta))

        if ($archivo.StartsWith($root) -and (Test-Path $archivo -PathType Leaf)) {
            $ext = [System.IO.Path]::GetExtension($archivo).ToLower()
            $tipo = $mime[$ext]
            if (-not $tipo) { $tipo = 'application/octet-stream' }
            $bytes = [System.IO.File]::ReadAllBytes($archivo)
            $ctx.Response.ContentType = $tipo
            $ctx.Response.ContentLength64 = $bytes.Length
            $ctx.Response.OutputStream.Write($bytes, 0, $bytes.Length)
        } else {
            $ctx.Response.StatusCode = 404
        }
        $ctx.Response.Close()
    }
} finally {
    $listener.Stop()
}
