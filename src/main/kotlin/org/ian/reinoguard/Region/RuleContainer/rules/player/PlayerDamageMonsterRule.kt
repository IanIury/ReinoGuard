package org.ian.reinoguard.Region.RuleContainer.rules.player

import org.bukkit.entity.Monster
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.ian.reinoguard.Region.RuleContainer.RegionRule

data class PlayerDamageMonsterRule(
    val enabled: Boolean = true
) : RegionRule {

    //Evento disparado quando um jogador causa dano a um monstro

    fun execute(event: EntityDamageByEntityEvent): Boolean {
        val damager = event.damager
        val entity = event.entity

        if (damager !is Player || entity !is Monster) {
            return false
        }

        if (!enabled) {
            event.isCancelled = true
            return true
        }

        return false
    }
}