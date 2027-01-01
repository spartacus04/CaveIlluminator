package me.spartacus04.caveilluminator.utils

import com.google.gson.TypeAdapter
import com.google.gson.stream.JsonReader
import com.google.gson.stream.JsonToken
import com.google.gson.stream.JsonWriter
import me.spartacus04.caveilluminator.block.CaveIlluminatorBlock
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.inventory.ItemStack

/**
 * Custom type adapter for cave illuminator save data.
 */
class IlluminatorTypeAdapter : TypeAdapter<HashMap<Location, CaveIlluminatorBlock>>() {
    override fun write(out: JsonWriter, value: HashMap<Location, CaveIlluminatorBlock>?) {
        if (value == null) {
            out.nullValue()
            return
        }

        out.beginObject()
        for ((location, illuminator) in value) {
            out.name(locationKey(location))
            out.beginObject()
            out.name("inventory")
            out.beginObject()
            for ((slot, item) in illuminator.inventory) {
                out.name(slot.toString())
                out.beginObject()
                out.name("material").value(item.type.name)
                out.name("amount").value(item.amount)
                out.endObject()
            }
            out.endObject()
            out.endObject()
        }
        out.endObject()
    }

    override fun read(`in`: JsonReader): HashMap<Location, CaveIlluminatorBlock>? {
        if (`in`.peek() == JsonToken.NULL) {
            `in`.nextNull()
            return null
        }

        val result = HashMap<Location, CaveIlluminatorBlock>()

        `in`.beginObject()
        while (`in`.hasNext()) {
            val location = parseLocationKey(`in`.nextName())
            val illuminator = CaveIlluminatorBlock.getOrCreate(location.block)

            `in`.beginObject()
            while (`in`.hasNext()) {
                when (`in`.nextName()) {
                    "inventory" -> {
                        `in`.beginObject()
                        while (`in`.hasNext()) {
                            val slot = `in`.nextName().toInt()
                            var material: Material? = null
                            var amount: Int? = null

                            `in`.beginObject()
                            while (`in`.hasNext()) {
                                when (`in`.nextName()) {
                                    "material" -> material = Material.valueOf(`in`.nextString())
                                    "amount" -> amount = `in`.nextInt()
                                    else -> `in`.skipValue()
                                }
                            }
                            `in`.endObject()

                            illuminator.inventory[slot] = ItemStack(
                                requireNotNull(material) { "Missing material for inventory slot $slot" },
                                requireNotNull(amount) { "Missing amount for inventory slot $slot" }
                            )
                        }
                        `in`.endObject()
                    }
                    else -> `in`.skipValue()
                }
            }
            `in`.endObject()

            result[location] = illuminator
        }
        `in`.endObject()

        return result
    }

    private fun locationKey(location: Location): String {
        val worldName = requireNotNull(location.world) { "Cannot serialize a location without a world" }.name
        return "$worldName:${location.blockX}:${location.blockY}:${location.blockZ}"
    }

    private fun parseLocationKey(key: String): Location {
        val parts = key.split(":")
        require(parts.size == 4) { "Malformed location key: $key" }

        val worldName = parts[0]
        val world = requireNotNull(Bukkit.getWorld(worldName)) { "World is not loaded: $worldName" }
        val x = parts[1].toInt()
        val y = parts[2].toInt()
        val z = parts[3].toInt()

        return Location(world, x.toDouble(), y.toDouble(), z.toDouble())
    }
}
