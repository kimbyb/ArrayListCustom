package org.example.teamcitytesting

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
   val arrayList = ArrayListCustom<Int>();

    arrayList.add(1);
    arrayList.add(2);
    arrayList.add(3);
    arrayList.add(4);
    arrayList.add(5);
    arrayList.add(6);
    arrayList.display();
    println()
    arrayList.size()
    println()
    arrayList.get(2)
    println()
    arrayList.removeOnIndex(2)
    arrayList.display()
}