package me.spartacus04.caveilluminator.utils

import me.spartacus04.caveilluminator.block.CaveIlluminatorBlock
import org.bukkit.block.Block
import org.bukkit.block.Skull
import org.bukkit.persistence.PersistentDataType

fun Block.setAsCaveIlluminator(): CaveIlluminatorBlock? {
    val state = this.state as? Skull ?: return null
    state.persistentDataContainer.set(CaveIlluminatorBlock.BLOCK_KEY, PersistentDataType.BOOLEAN, true)

    return CaveIlluminatorBlock.getOrCreate(this)
}

fun Block.isCaveIlluminator(): Boolean {
    val skull = this.state as? Skull ?: return false

    return skull.persistentDataContainer.has(
        CaveIlluminatorBlock.BLOCK_KEY,
        PersistentDataType.BOOLEAN
    )
}

fun Block.asCaveIlluminator(): CaveIlluminatorBlock? {
    if (!isCaveIlluminator()) return null

    return CaveIlluminatorBlock.getOrCreate(this)
}

// fun Block.setAsPlacedByIlluminator(caveIlluminatorBlock: CaveIlluminatorBlock) {

// }

// fun Block.resetPlacedByIlluminator() {

// }

// fun Block.getParentIlluminator(): CaveIlluminatorBlock? {

// }