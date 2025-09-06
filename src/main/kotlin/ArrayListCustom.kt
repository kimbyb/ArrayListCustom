package org.example.teamcitytesting

import jdk.internal.util.jar.JarIndex

class ArrayListCustom<T> {
    private var data = arrayOfNulls<Any>(2)
    private var size = 0

    //resize array
    private fun grow() {
        val newCapacity = data.size * 2;
        val newArray = arrayOfNulls<Any>(newCapacity)

        //interation via indexes
        for (i in data.indices) {
            newArray[i] = data[i]
        }
        data = newArray
    }

    //add an element to the end
    fun add(element: T) {
        if (size == data.size) {
            grow();
        }
        data[size] = element
        size++
    }

    //get an element on index
    fun get(index: Int): T {
        if (index < 0 || index >= size) {
            throw IndexOutOfBoundsException("Index $index is bigger than size")
        }
        return println(data[index]) as T
    }

    //remove on given index
    fun removeOnIndex(index: Int) {
        if (index < 0 || index >= size) {
            throw IndexOutOfBoundsException("Index $index is bigger than size")
        }
        for (i in index until size- 1) {
            data[i] = data[i+1]
        }
        data[size - 1] = null
        size--
    }

    //size of an array
    fun size() {
        var counter = 0;
        for (i in 0 until size)   {
            counter++
        }
        println(counter)
    }

    //print all array
    fun display() {
        for (i in 0 until size) {
            print("${data[i]} ")
        }
    }
}