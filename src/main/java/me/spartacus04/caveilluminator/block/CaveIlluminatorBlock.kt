package me.spartacus04.caveilluminator.block

import com.google.gson.reflect.TypeToken
import me.spartacus04.caveilluminator.CaveIlluminator
import me.spartacus04.caveilluminator.CaveIlluminator.Companion.INSTANCE
import org.bukkit.Location
import org.bukkit.NamespacedKey
import org.bukkit.block.Block
import org.bukkit.inventory.ItemStack

class CaveIlluminatorBlock(plugin: CaveIlluminator, private val block: Block) {
    val particleManager: ParticleManager = ParticleManager(plugin, block)
    val inventory: HashMap<Int, ItemStack> = HashMap()

    init {
        particleManager.startParticles()
    }

    fun destroy() {
        stopParticles()
        synchronized(blockMap) {
            blockMap.remove(block.location)
        }
    }

    fun stopParticles() {
        particleManager.stopParticles()
    }

    companion object {
        val PLACED_BY_KEY = NamespacedKey(INSTANCE, "parent_illuminator")
        val BLOCK_KEY = NamespacedKey(INSTANCE, "custom_block")

        private val saveFile = INSTANCE.dataFolder.resolve("saves.json")
        
        private val blockMap = HashMap<Location, CaveIlluminatorBlock>()
        // There should also be a task manager that saves the current task of each block to a JSON file, and loads it on startup to resume them.

        private fun save() {
            INSTANCE.scheduler.runTaskAsynchronously {
                saveFile.writeText(INSTANCE.gson.toJson(blockMap))
            }
        }

        fun reloadBlocks() {
            if(!saveFile.exists()) return
            
            val loadedMap: HashMap<Location, CaveIlluminatorBlock> = INSTANCE.gson.fromJson(
                saveFile.readText(),
                object : TypeToken<HashMap<Location, CaveIlluminatorBlock>>() {}.type
            )
            
            synchronized(blockMap) {
                blockMap.clear()
                blockMap.putAll(loadedMap)
            }
        }

        fun getOrCreate(block: Block): CaveIlluminatorBlock {
            synchronized(blockMap) {
                if (!blockMap.containsKey(block.location)) {
                    blockMap[block.location] = CaveIlluminatorBlock(INSTANCE, block)
                    save()
                }

                return blockMap[block.location]!!
            }
        }
    }
}