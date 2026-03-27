fun main() {
    /*
    for loop used to iterate through a collection:array,list
     */
    val students = listOf("Jack", "mary", "kamau", "Luke")
    println(students)
    //loop through a list
    for (x in students) {
        println(x)
    }
    //looping through an array
    var fruits = arrayOf("apple", "orange", "kiwi", "mango")
    for (fruit in fruits) {
        println(fruit)
    }
    //looping through a range2..8
    for (y in 2..8) {
        println(y)
    }
    //loop through range e-j
}
