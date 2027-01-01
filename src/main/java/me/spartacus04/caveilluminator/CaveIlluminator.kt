package me.spartacus04.caveilluminator

import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import me.spartacus04.caveilluminator.utils.CraftingManager
import me.spartacus04.caveilluminator.utils.IlluminatorTypeAdapter
import me.spartacus04.caveilluminator.block.CaveIlluminatorBlock
import me.spartacus04.caveilluminator.commands.BlockCommand
import me.spartacus04.caveilluminator.commands.ReloadCommand
import me.spartacus04.caveilluminator.config.Config
import me.spartacus04.caveilluminator.listeners.BlockListener
import me.spartacus04.colosseum.ColosseumPlugin
import me.spartacus04.colosseum.config.FileBind
import me.spartacus04.colosseum.utils.version.MinecraftServerVersion
import org.bstats.bukkit.Metrics
import org.bukkit.Location

@Suppress("unused")
class CaveIlluminator : ColosseumPlugin() {
    override val gsonBuilder: GsonBuilder.() -> Unit = {
        registerTypeAdapter(
            object : TypeToken<HashMap<Location, CaveIlluminatorBlock>>() {}.type,
            IlluminatorTypeAdapter()
        )
    }

    override val i18n = i18nBuilder {
        loadInternalLanguageDirectory("langs")
        loadExternalLanguageFiles(dataFolder.resolve("lang.json"), "custom", "langs/en_US")
        setDefaultLocale("en_us")
        this.setLanguagesToLower(true)
    }

    override fun onEnable() {
        INSTANCE = this
        VERSION = this.serverVersion
        CONFIG = FileBind.create(Config::class.java)

        craftingManager.reloadRecipes()
        CaveIlluminatorBlock.reloadBlocks()

        registerCommands {
            registerMainCommand(
                "instantrestock",
                ReloadCommand::class.java,
                BlockCommand::class.java,
            )
        }

        registerListeners(
            BlockListener::class.java
        )

        if(CONFIG.ALLOW_METRICS)
            Metrics(this, 32812)

        if(CONFIG.CHECK_FOR_UPDATES)
            checkForUpdates("spartacus04/CaveIlluminator") {
                if(it != description.version) {
                    colosseumLogger.infoI18n(this, "update-available")
                    colosseumLogger.url("https://modrinth.com/plugin/cave-illuminator")
                }
            }

        colosseumLogger.confirm("Enabled CaveIlluminator!")
    }

    override fun onDisable() {
        colosseumLogger.warn("Disabled CaveIlluminator!")
    }

    val craftingManager by lazy { CraftingManager(this) }

    companion object {
        lateinit var INSTANCE: CaveIlluminator
        lateinit var CONFIG: Config
        lateinit var VERSION: MinecraftServerVersion
    }
}
