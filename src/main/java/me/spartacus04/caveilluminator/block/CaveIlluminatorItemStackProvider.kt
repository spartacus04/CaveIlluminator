package me.spartacus04.caveilluminator.block

import de.tr7zw.nbtapi.NBT
import me.spartacus04.caveilluminator.CaveIlluminator.Companion.VERSION
import me.spartacus04.caveilluminator.utils.Constants
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.SkullMeta
import org.bukkit.persistence.PersistentDataType

object CaveIlluminatorItemStackProvider {
    /**
     * Creates an ItemStack representing the custom Cave Illuminator block.
     * The block is represented as a player head with a custom texture.
     *
     * @return An ItemStack of the custom Cave Illuminator block.
     */
    private fun buildItemStack(): ItemStack {
        val stack = ItemStack(Material.PLAYER_HEAD)

        if(VERSION >= "1.18.1") {
            // Use spigot API
            val profile = Bukkit.createPlayerProfile(Constants.ILLUMINATOR_PROFILE_UUID, "")

            @Suppress("UsePropertyAccessSyntax")
            profile.setTextures(profile.textures.apply {
                skin = Constants.TEXTURE_URL
            })

            stack.itemMeta = stack.itemMeta.apply {
                (this as SkullMeta).ownerProfile = profile
            }
        } else {
            NBT.modify(stack) {
                val skullOwnerCompound = it.getOrCreateCompound("SkullOwner")

                skullOwnerCompound.setUUID("Id", Constants.ILLUMINATOR_PROFILE_UUID)

                skullOwnerCompound
                    .getOrCreateCompound("Properties")
                    .getCompoundList("textures")
                    .addCompound()
                    .setString("Value", Constants.TEXTURE_VALUE)
            }
        }

        stack.itemMeta = stack.itemMeta!!.apply {
            // TODO: use i18n
            @Suppress("UsePropertyAccessSyntax")
            setDisplayName("§6Cave Illuminator")
            setLore(listOf(
                "§7A block that illuminates nearby caves.",
            ))

            persistentDataContainer.set(
                CaveIlluminatorBlock.BLOCK_KEY,
                PersistentDataType.BOOLEAN,
                true
            )
        }

        return stack
    }

    private val stack by lazy { buildItemStack() }

    val itemStack
        get() = stack.clone()
}