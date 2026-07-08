package org.ian.reinoguard.Region.RuleContainer.rules.mob

import org.bukkit.entity.Monster
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.ian.reinoguard.Region.RuleContainer.RegionRule

data class MonsterDamagePlayerRule(
    val enabled: Boolean = true
) : RegionRule {

    //Evento disparado quando um monstro tenta causar dano a um jogador

    fun execute(event: EntityDamageByEntityEvent): Boolean {
        val damager = event.damager
        val entity = event.entity

        if (damager !is Monster || entity !is Player) {
            return false
        }

        if (!enabled) {
            event.isCancelled = true
            return true
        }

        return false
    }
}