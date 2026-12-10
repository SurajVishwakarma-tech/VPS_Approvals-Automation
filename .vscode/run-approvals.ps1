$ErrorActionPreference = 'Stop'

$userId = Read-Host 'VPS user ID'
$securePassword = Read-Host 'VPS password' -AsSecureString
$passwordPointer = [IntPtr]::Zero
$exitCode = 1

try {
    if ([string]::IsNullOrWhiteSpace($userId) -or $securePassword.Length -eq 0) {
        throw 'Both VPS user ID and password are required.'
    }

    $passwordPointer = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($securePassword)
    $env:VPS_USER_ID = $userId.Trim()
    $env:VPS_USER_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($passwordPointer)
    $env:VPS_BASE_URL = 'https://vps.revoltmotors.com/vps'
    $env:VPS_HEADLESS = 'false'
    $buildDirectory = Join-Path $env:TEMP 'VPS_Approvals_Automation_build'

    & gradle "-PcustomBuildDir=$buildDirectory" clean test
    $exitCode = $LASTEXITCODE
}
finally {
    Remove-Item Env:VPS_USER_ID, Env:VPS_USER_PASSWORD, Env:VPS_BASE_URL, Env:VPS_HEADLESS `
        -ErrorAction SilentlyContinue
    if ($passwordPointer -ne [IntPtr]::Zero) {
        [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($passwordPointer)
    }
}

exit $exitCode
