package org.ian.reinoguard.Region

import org.ian.reinoguard.Region.BehaviorContainer.BehaviorContainer
import org.ian.reinoguard.Region.ComponentContainer.ComponentContainer
import org.ian.reinoguard.Region.Bounds.RegionBounds

class Region(
    val id: RegionId,
    val bounds: RegionBounds
) {

    val components = ComponentContainer()

    val behaviors = BehaviorContainer()

    var parent: Region? = null

    val children = mutableSetOf<Region>()

}