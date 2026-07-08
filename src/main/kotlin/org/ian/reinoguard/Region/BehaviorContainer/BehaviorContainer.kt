package org.ian.reinoguard.Region.BehaviorContainer

import kotlin.reflect.KClass

class BehaviorContainer {

    val behaviors =
        mutableMapOf<KClass<out RegionBehavior>, RegionBehavior>()

    fun add(behavior: RegionBehavior) {
        behaviors[behavior::class] = behavior
    }

    inline fun <reified T : RegionBehavior> get(): T? {
        return behaviors[T::class] as? T
    }

    inline fun <reified T : RegionBehavior> has(): Boolean {
        return T::class in behaviors
    }

    inline fun <reified T : RegionBehavior> remove() {
        behaviors.remove(T::class)
    }

    fun all(): Collection<RegionBehavior> {
        return behaviors.values
    }
}