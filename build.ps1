$ErrorActionPreference = "Stop"

$root = $PSScriptRoot
$connector = Join-Path (Join-Path $root "lib") "mysql-connector-j-8.0.33.jar"
$outPath = Join-Path $root "out"
$srcPath = Join-Path $root "db"
$propFile = Join-Path $srcPath "db.properties"

# Clean
if (Test-Path $outPath) { Remove-Item -Recurse -Force $outPath }
New-Item -ItemType Directory -Force -Path $outPath | Out-Null

# Find all Java sources and quote each path
$sources = Get-ChildItem -Path $srcPath -Recurse -Filter "*.java" | ForEach-Object { "`"$($_.FullName)`"" }

Write-Host "Compiling $($sources.Count) source files..."

$argList = @("-cp", "`"$connector`"", "-d", "`"$outPath`"") + $sources
$proc = Start-Process -NoNewWindow -Wait -PassThru -FilePath "javac" -ArgumentList $argList
if ($proc.ExitCode -ne 0) {
    Write-Host "Compilation FAILED!" -ForegroundColor Red
    exit 1
}

# Copy resources
Copy-Item $propFile -Destination $outPath -Force

Write-Host "Compilation successful!" -ForegroundColor Green
Write-Host ""
Write-Host "Starting application..."

$cp = "`"$connector`";`"$outPath`""
$javaArgs = @("-cp", $cp, "Hospital.Management.System.Login")
Start-Process -NoNewWindow -Wait -PassThru -FilePath "java" -ArgumentList $javaArgs
