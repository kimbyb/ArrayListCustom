package org.example.teamcitytesting

class ArrayListCustom<T>: ArrayListInterface<T> {
    private var data = arrayOfNulls<Any>(2)
    private var size = 0

    //resize array
    override fun grow() {
        val newCapacity = data.size * 2;
        val newArray = arrayOfNulls<Any>(newCapacity)

        //interation via indexes
        for (i in data.indices) {
            newArray[i] = data[i]
        }
        data = newArray
    }

    //add an element to the end
    override fun add(element: T) {
        if (size == data.size) {
            grow();
        }
        data[size] = element
        size++
    }

    //get an element on index
    override fun get(index: Int): T {
        if (index < 0 || index >= size) {
            throw IndexOutOfBoundsException("Index $index is bigger than size")
        }
        val element = data[index] as T
        println(element)
        return element
    }

    //remove on given index
    override fun removeOnIndex(index: Int) {
        if (index < 0 || index >= size) {
            throw IndexOutOfBoundsException("Index $index is bigger than size")
        }
        for (i in index until size- 1) {
            data[i] = data[i+1]
        }
        data[size - 1] = null
        size--
    }

    //set element on index
    override fun set(index: Int, value: T) {
        if (index < 0 || index >= size) {
            throw IndexOutOfBoundsException("Index $index is bigger than size")
        }
        data[index] = value
    }

    //size of an array
    override fun size(): Int {
        var counter = 0;
        for (i in 0 until size)   {
            counter++
        }
        println(counter)
        return counter
    }

    //print all array
    override fun display() {
        for (i in 0 until size) {
            print("${data[i]} ")
        }
    }
}