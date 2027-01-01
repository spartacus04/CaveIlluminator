package me.spartacus04.caveilluminator.block

import me.spartacus04.caveilluminator.CaveIlluminator
import me.spartacus04.caveilluminator.utils.isCaveIlluminator
import me.spartacus04.colosseum.scheduler.ColosseumRunnable
import me.spartacus04.colosseum.scheduler.scheduling.ScheduledTask
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.block.Block


class ParticleManager(private val plugin: CaveIlluminator, private val block: Block) {
    private var task: ScheduledTask? = null

    fun startParticles() {
        task = plugin.scheduler.runTaskTimer({
            if(!block.isCaveIlluminator()) {
                stopParticles()
                return@runTaskTimer
            }

            val particleLoc = block.location.clone().add(0.5, 0.5, 0.5)

            block.world.spawnParticle(
                Particle.FLAME,
                particleLoc,
                1,
                0.2, 0.2, 0.2,
                0.0
            )
        }, 0L, 5L)
    }

    fun stopParticles() {
        task?.cancel()
        task = null
    }
}