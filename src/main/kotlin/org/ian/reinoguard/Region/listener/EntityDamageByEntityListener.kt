package org.ian.reinoguard.Region.listener

import org.bukkit.World
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.ian.reinoguard.Region.RegionManager
import org.ian.reinoguard.Region.RuleContainer.RuleContainer
import org.ian.reinoguard.Region.RuleContainer.rules.player.PvpRule


class EntityDamageByEntityListener(val regionManager: RegionManager) : Listener {

    @EventHandler(ignoreCancelled = true)
    fun onDamage(event: EntityDamageByEntityEvent) {
        val damager = event.damager
        val entity = event.entity
        val locD = damager.location
        val locE = entity.location
        val worldD : World = damager.world
        val worldE : World = entity.world

        val listregion = regionManager.find(worldE.uid, locE.blockX, locE.blockY, locE.blockZ)
        val region = regionManager.highestPriority(listregion)
        val ruleContainer = region?.components?.get<RuleContainer>()

        if (ruleContainer?.get<PvpRule>()?.execute(event) == true) return



        /*val region = RegionManager.find(world.uid,loc.blockX,loc.blockY,loc.blockZ).highestPriority()
        region?.components?.get<RuleContainer>()?.get<PvpRule>()?.enabled?.let { enabled ->
            if (enabled) {
                event.isCancelled = true
            }
        }*/

    }

}