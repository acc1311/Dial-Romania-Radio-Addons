param(
  [string]$Catalog = "$PSScriptRoot\..\stations\romania.json",
  [int]$TimeoutSec = 10
)
$ErrorActionPreference = 'Continue'
$data = Get-Content -Raw -Encoding UTF8 $Catalog | ConvertFrom-Json
$results = @()
foreach ($s in $data.stations) {
  $tmp = Join-Path $env:TEMP ("dial_radio_" + $s.id + ".bin")
  if (Test-Path $tmp) { Remove-Item $tmp -Force -ErrorAction SilentlyContinue }
  $http = & curl.exe -L -r 0-2048 --max-time $TimeoutSec -s -o $tmp -w "%{http_code}" $s.streamUrl 2>$null
  $bytes = if (Test-Path $tmp) { (Get-Item $tmp).Length } else { 0 }
  $ok = ($bytes -gt 0)
  $results += [pscustomobject]@{ station=$s.name; ok=$ok; http=$http; bytes=$bytes; url=$s.streamUrl }
  if (Test-Path $tmp) { Remove-Item $tmp -Force -ErrorAction SilentlyContinue }
}
$results | Format-Table -AutoSize
$failed = @($results | Where-Object { -not $_.ok })
Write-Output ""
Write-Output ("OK: {0}/{1}" -f ($results.Count - $failed.Count), $results.Count)
if ($failed.Count -gt 0) { exit 1 }
