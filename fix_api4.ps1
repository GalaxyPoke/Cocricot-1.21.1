$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$dst = Join-Path $root "src\main\java\kiko"
$utf8NoBom = New-Object System.Text.UTF8Encoding $false

$files = Get-ChildItem -Path $dst -Recurse -Filter "*.java"
$changed = 0
foreach ($file in $files) {
    $content = [System.IO.File]::ReadAllText($file.FullName, [System.Text.Encoding]::UTF8)
    $orig = $content

    # === 1. Fix remaining Custom_SlideDoorBlock(BlockSetType.field_42823, settings) ===
    # Constructor now only takes Settings
    $content = $content.Replace('new Custom_SlideDoorBlock(BlockSetType.field_42823, ', 'new Custom_SlideDoorBlock(')

    # === 2. Fix lightLevel -> luminance ===
    $content = $content.Replace('.lightLevel(lit -> 15)', '.luminance(state -> 15)')
    $content = $content.Replace('.lightLevel(lit -> 10)', '.luminance(state -> 10)')
    $content = $content.Replace('.lightLevel(lit -> 7)', '.luminance(state -> 7)')

    # === 3. Fix Blocks.DARK_RED2 -> Blocks.DARK_OAK_PLANKS ===
    $content = $content.Replace('Blocks.DARK_RED2', 'Blocks.DARK_OAK_PLANKS')

    # === 4. Fix SoundEvent.field_12651 -> NoteBlockInstrument.BASS ===
    # instrument() takes NoteBlockInstrument, not SoundEvent
    $content = $content.Replace('.instrument(SoundEvent.field_12651)', '.instrument(NoteBlockInstrument.BASS)')

    # === 5. Fix BlockSoundGroup.field_28696 -> BlockSoundGroup.WOOL ===
    # For paper/fabric wall decorations
    $content = $content.Replace('BlockSoundGroup.field_28696', 'BlockSoundGroup.WOOL')

    # === 6. Fix Items.FROGLIGHT -> Items.OCHRE_FROGLIGHT ===
    $content = $content.Replace('Items.FROGLIGHT', 'Items.OCHRE_FROGLIGHT')

    # === 7. Add NoteBlockInstrument import if needed ===
    if ($content.Contains('NoteBlockInstrument.BASS') -and -not $content.Contains('import net.minecraft.block.enums.NoteBlockInstrument;')) {
        if ($content.Contains('import net.minecraft.block.enums.SlabType;')) {
            $content = $content.Replace(
                'import net.minecraft.block.enums.SlabType;',
                "import net.minecraft.block.enums.SlabType;`nimport net.minecraft.block.enums.NoteBlockInstrument;")
        } elseif ($content.Contains('import net.minecraft.block.AbstractBlock;')) {
            $content = $content.Replace(
                'import net.minecraft.block.AbstractBlock;',
                "import net.minecraft.block.AbstractBlock;`nimport net.minecraft.block.enums.NoteBlockInstrument;")
        }
    }

    if ($content -ne $orig) {
        [System.IO.File]::WriteAllText($file.FullName, $content, $utf8NoBom)
        $changed++
    }
}
Write-Host "Fixed API v4 in $changed files."
