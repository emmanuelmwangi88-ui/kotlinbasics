class student(var name:String,var age:Int,course:String){
    fun info(course: Any) {
        println("student name is $name and age is $age, course: $course")
    }
}
fun main(){
    //create an object
    val student1=student(name="Jane",age=20,course="MIT")
    student1.info(student1)
    //create another object
    val student2=student(name="Jasmine",age=20,course="DataAnalytics")
    student2.info(student2)
}