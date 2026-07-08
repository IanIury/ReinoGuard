package org.ian.reinoguard.Region.Bounds

import java.util.UUID


class BoxBounds(
    override val world: UUID,
    x1: Int,
    y1: Int,
    z1: Int,
    x2: Int,
    y2: Int,
    z2: Int
) : RegionBounds,  ChunkIndexable {

    override val minX = minOf(x1, x2)
    val minY = minOf(y1, y2)
    override val minZ = minOf(z1, z2)

    override val maxX = maxOf(x1, x2)
    val maxY = maxOf(y1, y2)
    override val maxZ = maxOf(z1, z2)

    override fun contains(world: UUID, x: Int, y: Int, z: Int): Boolean {
        if (this.world != world) return false

        return x in minX..maxX &&
                y in minY..maxY &&
                z in minZ..maxZ
    }
}