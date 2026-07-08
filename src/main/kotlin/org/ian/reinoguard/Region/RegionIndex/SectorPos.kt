package org.ian.reinoguard.Region.RegionIndex

@JvmInline
value class SectorPos(val packed: Long) {
    companion object {
        fun of(x: Int, z: Int): SectorPos {
            return SectorPos(PosPack.pack(x, z))
        }
    }

    val x: Int get() = PosPack.unpackX(packed)
    val z: Int get() = PosPack.unpackZ(packed)
}