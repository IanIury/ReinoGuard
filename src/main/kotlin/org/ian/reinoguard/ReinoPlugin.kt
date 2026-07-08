package org.ian.reinoguard

import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.scheduler.BukkitTask
import org.ian.reinoguard.Region.RegionManager
import org.ian.reinoguard.Region.Task.TaskScheduler
import org.ian.reinoguard.Region.listener.EntityDamageByEntityListener

class ReinoPlugin : JavaPlugin() {

    /*
    object companion {
        lateinit var instance: ReinoPlugin
    }*/

    lateinit var regionManager: RegionManager
    lateinit var bukkitTask: BukkitTask



    override fun onEnable() {

        //ReinoPlugin.companion.instance = this

        regionManager = RegionManager()
        bukkitTask=Bukkit.getScheduler().runTaskTimer(this, TaskScheduler()::tick, 1, 1)


        server.pluginManager.registerEvents(EntityDamageByEntityListener(regionManager), this)
    }

    override fun onDisable() {
        // Plugin shutdown logic
    }


    private fun RegistryEvents(){}
}
