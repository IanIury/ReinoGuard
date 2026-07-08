package org.ian.reinoguard.Region.Bounds

import java.util.UUID

interface RegionBounds {

    fun contains(
        world: UUID,
        x: Int,
        y: Int,
        z: Int
    ): Boolean

}