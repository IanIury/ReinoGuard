package org.ian.reinoguard.Region.Bounds

import java.util.UUID


class WorldBounds(
    private val world: UUID
) : RegionBounds {

    override fun contains(
        world: UUID,
        x: Int,
        y: Int,
        z: Int
    ): Boolean {
        return this.world == world
    }
}