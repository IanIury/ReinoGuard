package org.ian.reinoguard.Region

import org.ian.reinoguard.Region.Bounds.ChunkIndexable
import org.ian.reinoguard.Region.Bounds.WorldBounds
import org.ian.reinoguard.Region.ComponentContainer.components.RegionPriorityComponent
import org.ian.reinoguard.Region.RegionIndex.ChunkNode
import org.ian.reinoguard.Region.RegionIndex.ChunkPos
import org.ian.reinoguard.Region.RegionIndex.SectorNode
import org.ian.reinoguard.Region.RegionIndex.SectorPos
import org.ian.reinoguard.Region.RegionIndex.WorldNode
import java.util.UUID

class RegionManager {

    companion object {
        const val CHUNKS_PER_SECTOR = 1024
        private const val SECTOR_SHIFT = 10 // 1024 = 2^10
    }

    private val worlds = mutableMapOf<UUID, WorldNode>()

    fun getWorld(world: UUID): WorldNode? {
        return worlds[world]
    }

    fun getOrCreateWorld(world: UUID): WorldNode {
        return worlds.getOrPut(world) {
            WorldNode(
                world = world,
                worldRegion = Region(
                    id = RegionId(UUID.randomUUID()),
                    bounds = WorldBounds(world)
                )
            )
        }
    }

    fun find(
        world: UUID,
        x: Int,
        y: Int,
        z: Int
    ): List<Region> {

        val worldNode = worlds[world] ?: return emptyList()

        val result = ArrayList<Region>(4)
        result += worldNode.worldRegion

        val chunkX = x shr 4
        val chunkZ = z shr 4

        val sectorX = chunkX shr SECTOR_SHIFT
        val sectorZ = chunkZ shr SECTOR_SHIFT

        val sector = worldNode.sectors[
            SectorPos.of(sectorX, sectorZ)
        ] ?: return result

        val chunk = sector.chunks[
            ChunkPos.of(chunkX, chunkZ)
        ] ?: return result

        for (region in chunk.regions) {
            if (region.bounds.contains(world, x, y, z)) {
                result += region
            }
        }

        return result
    }

    fun register(region: Region) {
        val bounds = region.bounds

        if (bounds !is ChunkIndexable) return

        val worldNode = getOrCreateWorld(bounds.world)

        val minChunkX = bounds.minX shr 4
        val maxChunkX = bounds.maxX shr 4
        val minChunkZ = bounds.minZ shr 4
        val maxChunkZ = bounds.maxZ shr 4

        for (chunkX in minChunkX..maxChunkX) {
            for (chunkZ in minChunkZ..maxChunkZ) {

                val sectorX = chunkX shr SECTOR_SHIFT
                val sectorZ = chunkZ shr SECTOR_SHIFT

                val sector = worldNode.sectors.getOrPut(
                    SectorPos.of(sectorX, sectorZ)
                ) {
                    SectorNode()
                }

                val chunk = sector.chunks.getOrPut(
                    ChunkPos.of(chunkX, chunkZ)
                ) {
                    ChunkNode()
                }

                chunk.regions += region
            }
        }
    }

    fun unregister(region: Region) {
        val bounds = region.bounds

        if (bounds !is ChunkIndexable) return

        val worldNode = worlds[bounds.world] ?: return

        val minChunkX = bounds.minX shr 4
        val maxChunkX = bounds.maxX shr 4
        val minChunkZ = bounds.minZ shr 4
        val maxChunkZ = bounds.maxZ shr 4

        for (chunkX in minChunkX..maxChunkX) {
            for (chunkZ in minChunkZ..maxChunkZ) {

                val sectorX = chunkX shr SECTOR_SHIFT
                val sectorZ = chunkZ shr SECTOR_SHIFT

                val sectorPos = SectorPos.of(sectorX, sectorZ)
                val sector = worldNode.sectors[sectorPos] ?: continue

                val chunkPos = ChunkPos.of(chunkX, chunkZ)
                val chunk = sector.chunks[chunkPos] ?: continue

                chunk.regions.remove(region)

                if (chunk.regions.isEmpty()) {
                    sector.chunks.remove(chunkPos)
                }

                if (sector.chunks.isEmpty()) {
                    worldNode.sectors.remove(sectorPos)
                }
            }
        }

        if (worldNode.sectors.isEmpty()) {
            worlds.remove(bounds.world)
        }
    }


    fun highestPriority(regions: List<Region>): Region? {
        return regions.maxByOrNull {
            it.components
                .get<RegionPriorityComponent>()
                ?.priority ?: 0
        }
    }

    /*
    fun Iterable<Region>.highestPriority(): Region? {
            return this
            //.mapNotNull { it.components.get<RegionPriorityComponent>() }
            .maxByOrNull { it.components.get<RegionPriorityComponent>()?.priority ?: 0}
    }*/

}