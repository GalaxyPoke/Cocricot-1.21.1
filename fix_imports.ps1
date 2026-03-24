$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$dst = Join-Path $root "src\main\java\kiko"
$utf8NoBom = New-Object System.Text.UTF8Encoding $false

$importFixes = @{
    'import net.minecraft.Entity;' = 'import net.minecraft.entity.Entity;'
    'import net.minecraft.LivingEntity;' = 'import net.minecraft.entity.LivingEntity;'
    'import net.minecraft.HorizontalFacingBlock;' = 'import net.minecraft.block.HorizontalFacingBlock;'
    'import net.minecraft.BlockHalf;' = 'import net.minecraft.block.enums.BlockHalf;'
    'import net.minecraft.block.BlockSoundGroup;' = 'import net.minecraft.sound.BlockSoundGroup;'
    'import net.minecraft.StairShape;' = 'import net.minecraft.block.enums.StairShape;'
    'import net.minecraft.SlabBlock;' = 'import net.minecraft.block.SlabBlock;'
    'import net.minecraft.WorldView;' = 'import net.minecraft.world.WorldView;'
    'import net.minecraft.AbstractFireBlock;' = 'import net.minecraft.block.AbstractFireBlock;'
    'import net.minecraft.Random;' = 'import net.minecraft.util.math.random.Random;'
    'import net.minecraft.ParticleTypes;' = 'import net.minecraft.particle.ParticleTypes;'
    'import net.minecraft.SimpleParticleType;' = 'import net.minecraft.particle.SimpleParticleType;'
    'import net.minecraft.FenceBlock;' = 'import net.minecraft.block.FenceBlock;'
    'import net.minecraft.FenceGateBlock;' = 'import net.minecraft.block.FenceGateBlock;'
    'import net.minecraft.SlabType;' = 'import net.minecraft.block.enums.SlabType;'
    'import net.minecraft.DoubleBlockHalf;' = 'import net.minecraft.block.enums.DoubleBlockHalf;'
    'import net.minecraft.BlockEntity;' = 'import net.minecraft.block.entity.BlockEntity;'
    'import net.minecraft.SoundEvent;' = 'import net.minecraft.sound.SoundEvent;'
    'import net.minecraft.BlockSetType;' = 'import net.minecraft.block.BlockSetType;'
}

$files = Get-ChildItem -Path $dst -Recurse -Filter "*.java"
$changed = 0
foreach ($file in $files) {
    $content = [System.IO.File]::ReadAllText($file.FullName, [System.Text.Encoding]::UTF8)
    $modified = $false
    foreach ($key in $importFixes.Keys) {
        if ($content.Contains($key)) {
            $content = $content.Replace($key, $importFixes[$key])
            $modified = $true
        }
    }
    if ($modified) {
        [System.IO.File]::WriteAllText($file.FullName, $content, $utf8NoBom)
        $changed++
    }
}
Write-Host "Fixed imports in $changed files."
