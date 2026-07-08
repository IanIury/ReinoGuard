package org.ian.reinoguard.Region.Bounds

import java.util.UUID


interface ChunkIndexable {

    val world: UUID

    val minX: Int
    val maxX: Int

    val minZ: Int
    val maxZ: Int
}