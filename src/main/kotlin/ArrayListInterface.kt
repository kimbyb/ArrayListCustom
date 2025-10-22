package org.example.teamcitytesting

interface ArrayListInterface<T> {

    fun grow()

    fun add(value: T)

    fun get(index: Int): T

    fun removeOnIndex(index: Int)

    fun set(index: Int, value: T)

    fun size(): Int

    fun display()
}