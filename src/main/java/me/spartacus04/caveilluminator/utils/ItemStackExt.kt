package me.spartacus04.caveilluminator.utils

import me.spartacus04.caveilluminator.block.CaveIlluminatorBlock
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType

/**
 * Checks if the given ItemStack is a Cave Illuminator itemstack.
 *
 * @return true if the ItemStack is a Cave Illuminator itemstack, false otherwise.
 */
fun ItemStack.isCaveIlluminator(): Boolean {
    val meta = this.itemMeta ?: return false

    return meta.persistentDataContainer.has(
        CaveIlluminatorBlock.BLOCK_KEY,
        PersistentDataType.BOOLEAN
    )
}