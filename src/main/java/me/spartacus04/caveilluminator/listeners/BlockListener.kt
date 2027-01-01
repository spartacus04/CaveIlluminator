package me.spartacus04.caveilluminator.listeners

import me.spartacus04.caveilluminator.block.CaveIlluminatorItemStackProvider
import me.spartacus04.caveilluminator.utils.asCaveIlluminator
import me.spartacus04.caveilluminator.utils.isCaveIlluminator
import me.spartacus04.caveilluminator.utils.setAsCaveIlluminator
import me.spartacus04.colosseum.ColosseumPlugin
import me.spartacus04.colosseum.listeners.ColosseumListener
import org.bukkit.block.BlockFace
import org.bukkit.block.data.Rotatable
import org.bukkit.event.EventHandler
import org.bukkit.event.block.Action
import org.bukkit.event.block.BlockBreakEvent
import org.bukkit.event.block.BlockPlaceEvent
import org.bukkit.event.player.PlayerInteractEvent

@Suppress("unused")
class BlockListener(plugin: ColosseumPlugin) : ColosseumListener(plugin) {
    @EventHandler
    fun onBlockPlace(event: BlockPlaceEvent) {
        if(!event.itemInHand.isCaveIlluminator()) return

        event.block.setAsCaveIlluminator()

        val state = event.block.state

        // Avoid strange angles
        state.blockData = state.blockData.apply {
            if (this is Rotatable) {
                rotation = BlockFace.NORTH
            }
        }

        state.update()
    }

    @EventHandler
    fun onBlockBreak(event: BlockBreakEvent) {
        event.block.asCaveIlluminator()?.destroy()?.also {
            event.isDropItems = false
            event.block.world.dropItemNaturally(
                event.block.location.add(0.5, 0.5, 0.5),
                CaveIlluminatorItemStackProvider.itemStack
            )
        }
    }

    @EventHandler
    fun onBlockClick(event: PlayerInteractEvent) {
        val illuminator = event.clickedBlock?.asCaveIlluminator() ?: return
        if(event.action != Action.LEFT_CLICK_BLOCK) return

        // open GUI
    }
}