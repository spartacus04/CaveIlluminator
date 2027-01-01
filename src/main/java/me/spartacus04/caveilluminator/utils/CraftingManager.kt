package me.spartacus04.caveilluminator.utils

import me.spartacus04.caveilluminator.config.fields.BlockCraftingField
import me.spartacus04.caveilluminator.CaveIlluminator
import me.spartacus04.caveilluminator.CaveIlluminator.Companion.CONFIG
import me.spartacus04.caveilluminator.block.CaveIlluminatorBlock
import me.spartacus04.caveilluminator.block.CaveIlluminatorItemStackProvider
import org.bukkit.Material
import org.bukkit.inventory.ShapedRecipe

/**
 * Manages the crafting recipes for the Cave Illuminator plugin.
 * This object provides methods to add and remove custom crafting recipes for the Cave Illuminator block.
 */
class CraftingManager(private val plugin: CaveIlluminator) {
    /**
     * Reloads the crafting recipes for the Cave Illuminator block using the provided list of BlockCraftingField objects.
     * This method first removes all existing recipes added by the plugin, and then adds new recipes based on the provided crafting fields.
     */
    fun reloadRecipes() {
        removeAllRecipes()

        CONFIG.CUSTOM_BLOCK_CRAFTING.forEach {
            try {
                addRecipe(it)
            } catch (e: IllegalArgumentException) {
                plugin.colosseumLogger.error("Failed to add crafting recipe for Cave Illuminator: ${e.message}")
            }
        }
    }

    /**
     * Adds a custom crafting recipe to the server using the provided BlockCraftingField.
     *
     * @param craftingField The BlockCraftingField containing the shape and ingredients for the recipe.
     * @throws IllegalArgumentException if any of the ingredients are invalid materials.
     */
    fun addRecipe(craftingField: BlockCraftingField) {
        val recipe = ShapedRecipe(CaveIlluminatorBlock.BLOCK_KEY, CaveIlluminatorItemStackProvider.itemStack)

        recipe.shape(
            craftingField.SHAPE[0],
            craftingField.SHAPE[1],
            craftingField.SHAPE[2]
        )

        craftingField.INGREDIENTS.forEach { (key, value) ->
            val material = Material.matchMaterial(value.substringAfter(':'))

            if (material != null) {
                recipe.setIngredient(key, material)
            } else {
                throw IllegalArgumentException("Invalid material: $value")
            }
        }

        plugin.server.addRecipe(recipe)
    }

    /**
     * Removes all recipes that have been added by the plugin. This is useful for cleaning up after the plugin is disabled or reloaded.
     */
    fun removeAllRecipes() {
        plugin.server.removeRecipe(CaveIlluminatorBlock.BLOCK_KEY)
    }
}