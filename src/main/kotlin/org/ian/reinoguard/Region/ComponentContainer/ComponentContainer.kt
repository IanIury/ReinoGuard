package org.ian.reinoguard.Region.ComponentContainer

import kotlin.reflect.KClass

class ComponentContainer {

    val components =
        mutableMapOf<KClass<out RegionComponent>, RegionComponent>()

    fun add(component: RegionComponent) {
        components[component::class] = component
    }

    inline fun <reified T : RegionComponent> get(): T? {
        return components[T::class] as? T
    }

    inline fun <reified T : RegionComponent> has(): Boolean {
        return T::class in components
    }

    inline fun <reified T : RegionComponent> remove() {
        components.remove(T::class)
    }

    fun all(): Collection<RegionComponent> {
        return components.values
    }

}