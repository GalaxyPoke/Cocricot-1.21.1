$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$dst = Join-Path $root "src\main\java\kiko"

$replacements = @{
    # === SetDoubleBlock: DoubleBlockHalf enum ===
    'IntProperty.field_12607' = 'DoubleBlockHalf.LOWER'
    'IntProperty.field_12609' = 'DoubleBlockHalf.UPPER'
    
    # === Remaining methods ===
    'method_9558' = 'canSurvive'
    'method_26184' = 'canPlaceAt'
    'method_31600' = 'getTopYInclusive'
    'method_26166' = 'canReplace'
    'method_9581' = 'isExcludingAir'
    'method_26218' = 'getCollisionShape'
    'method_49099' = 'trySpreadFire'
    
    # === GlassBlock Pane methods ===
    'method_16703' = 'canWallConnect'
    'method_9549' = 'onPlaced'
    
    # === Remaining Blocks fields in ModBlocks ===
    'Blocks.field_10446' = 'Blocks.WHITE_WOOL'
    'Blocks.field_10503' = 'Blocks.OAK_LEAVES'
    'Blocks.field_10431' = 'Blocks.OAK_PLANKS'
    'Blocks.field_10085' = 'Blocks.IRON_BLOCK'
    'Blocks.field_10161' = 'Blocks.IRON_BARS'
    'Blocks.field_10415' = 'Blocks.FLOWER_POT'
    'Blocks.field_10113' = 'Blocks.BROWN_WOOL'
    'Blocks.field_10359' = 'Blocks.HAY_BLOCK'
    'Blocks.field_10314' = 'Blocks.RED_CONCRETE'
    'Blocks.field_10170' = 'Blocks.GREEN_WOOL'
    'Blocks.field_10146' = 'Blocks.BLACK_WOOL'
    'Blocks.field_10566' = 'Blocks.RED_WOOL'
}

$files = Get-ChildItem -Path $dst -Recurse -Filter "*.java"
foreach ($file in $files) {
    $content = [System.IO.File]::ReadAllText($file.FullName, [System.Text.Encoding]::UTF8)
    
    foreach ($key in $replacements.Keys) {
        $content = $content.Replace($key, $replacements[$key])
    }
    
    # Fix DoubleBlockHalf import where needed
    if ($content.Contains('DoubleBlockHalf') -and -not $content.Contains('import net.minecraft.block.enums.DoubleBlockHalf')) {
        $content = $content.Replace('package kiko.cocricot.blocks;', "package kiko.cocricot.blocks;`nimport net.minecraft.block.enums.DoubleBlockHalf;")
    }
    
    [System.IO.File]::WriteAllText($file.FullName, $content, [System.Text.Encoding]::UTF8)
}

Write-Host "Pass 6 complete! Processed $($files.Count) files."
