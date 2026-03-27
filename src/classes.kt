//a class is a blueprint of creating objects
//object is an instance of a class
//class-has properties and methods
class Person{
    //properties
    var name:String=""
    var age:Int=0
    var gender:String=""

    //method
    fun display_info(){
        println("name is $name and age is $age Gender is $gender")
    }

}
fun main() {
    //create an object
    val person1 = Person()
    person1.name = "Alan"
    person1.gender = "Male"
    person1.age = 20
    //call the display info
    person1.display_info()
    //create another object
    val person2 = Person()
    person2.name = "Lucy"
    person2.gender = "Female"
    person2.age = 18
    person2.display_info()
    //create another object
    //create another class
}
