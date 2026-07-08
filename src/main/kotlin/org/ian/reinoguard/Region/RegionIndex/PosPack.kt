package org.ian.reinoguard.Region.RegionIndex

object PosPack {
    fun pack(x: Int, z: Int): Long {
        return (x.toLong() shl 32) or (z.toLong() and 0xffffffffL)
    }

    fun unpackX(packed: Long): Int = (packed shr 32).toInt()
    fun unpackZ(packed: Long): Int = packed.toInt()
}