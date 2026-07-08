package org.ian.reinoguard.Region.RegionIndex

import org.ian.reinoguard.Region.Region
import java.util.UUID


class WorldNode(

    val world: UUID,

    val worldRegion: Region

) {

    val sectors = mutableMapOf<SectorPos, SectorNode>()

}