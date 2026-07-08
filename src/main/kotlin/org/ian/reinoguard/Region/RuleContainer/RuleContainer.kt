package org.ian.reinoguard.Region.RuleContainer

import org.ian.reinoguard.Region.ComponentContainer.RegionComponent
import kotlin.reflect.KClass

class RuleContainer : RegionComponent {

    val rules =
        mutableMapOf<KClass<out RegionRule>, RegionRule>()

    fun <T : RegionRule> add(rule: T): T {
        rules[rule::class] = rule
        return rule
    }

    inline fun <reified T : RegionRule> get(): T? {
        return rules[T::class] as? T
    }

    inline fun <reified T : RegionRule> getOrCreate(
        factory: () -> T
    ): T = get<T>() ?: add(factory())


    inline fun <reified T : RegionRule> has(): Boolean {
        return T::class in rules
    }

    inline fun <reified T : RegionRule> remove() {
        rules.remove(T::class)
    }

    inline fun <reified T : RegionRule> forEach(
        action: (T) -> Unit
    ) {
        for (rule in rules.values) {
            if (rule is T) {
                action(rule)
            }
        }
    }
}