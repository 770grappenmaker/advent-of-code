package com.grappenmaker.aoc

class Counter<K : Any>() : AbstractMutableMap<K, Int>() {
    private val underlying = hashMapOf<K, Int>()

    constructor(from: Map<K, Int>) : this() {
        underlying.putAll(from)
    }

    override val keys: MutableSet<K> get() = underlying.keys
    override val values: MutableCollection<Int> get() = underlying.values
    override val entries: MutableSet<MutableMap.MutableEntry<K, Int>> get() = underlying.entries

    override fun put(key: K, value: Int): Int? = underlying.put(key, value)
    override operator fun get(key: K) = underlying[key] ?: 0
}

fun <K : Any> Map<K, Int>.toCounter() = Counter(this)