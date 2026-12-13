[CmdletBinding()]
param(
    [string]$OutDir   = (Get-Location).Path,
    [switch]$Run,
    [string]$AssetPattern = "noClick"
)

$ErrorActionPreference = "Stop"
$repo = "GonzaStd/noClick"
$apiUrl = "https://api.github.com/repos/$repo/releases/latest"

Write-Host "-> Fetching latest release of $repo..." -ForegroundColor Cyan

$headers = @{ "User-Agent" = "pwsh-noClick-installer"; "Accept" = "application/vnd.github+json" }
if ($env:GITHUB_TOKEN) { $headers["Authorization"] = "Bearer $($env:GITHUB_TOKEN)" }

$release = Invoke-RestMethod -Uri $apiUrl -Headers $headers

$asset = $release.assets |
    Where-Object { $_.name -like "*.jar" -and $_.name -like "*$AssetPattern*" } |
    Select-Object -First 1

if (-not $asset) {
    throw "No .jar matching '*$AssetPattern*' found in release $($release.tag_name)"
}

$dest = Join-Path $OutDir $asset.name

Write-Host "-> Release: $($release.tag_name)"
Write-Host "-> Downloading $($asset.name) ..."
Invoke-WebRequest -Uri $asset.browser_download_url -OutFile $dest -Headers @{ "User-Agent" = "pwsh-noClick-installer" }

Write-Host "OK: saved to $dest" -ForegroundColor Green

if ($Run) {
    if (-not (Get-Command java -ErrorAction SilentlyContinue)) {
        throw "Java is not on PATH; cannot run the .jar"
    }
    Write-Host "-> Running: java -jar `"$dest`""
    & java -jar $dest
}