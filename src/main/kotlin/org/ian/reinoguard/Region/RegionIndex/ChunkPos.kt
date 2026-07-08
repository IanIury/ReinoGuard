package org.ian.reinoguard.Region.RegionIndex

@JvmInline
value class ChunkPos(val packed: Long) {
    companion object {
        fun of(x: Int, z: Int): ChunkPos {
            return ChunkPos(PosPack.pack(x, z))
        }
    }

    val x: Int get() = PosPack.unpackX(packed)
    val z: Int get() = PosPack.unpackZ(packed)
}