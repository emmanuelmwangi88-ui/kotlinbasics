//function block of code that does a specific task
fun main(){
    println("hello from main function")
    //calling the function
    firefox()
    firefox()
    greetings(name = "Luffy", age = 17)
    greetings(name = "mary", age = 18)
    greetings(name = "walter",age=20)
    //store the returned value in a variable
    var result=addtwonumbers(x=65, 35)
    println(result)
    //print the returned value
    println(addtwonumbers(x=86, 40))
    println(multiply(a=46,b=60))

}
//another function
fun firefox(){
    println("Hello this is a kotlin function")
}
//function with parameters
fun greetings(name:String,age:Int=18){
    println("hi $name you are $age years old")

}
//function with return keyword
fun addtwonumbers(x:Int, y:Int):Int{
    return x+y

}
//function that multiplys two numbers
//shorthand function
fun multiply(a:Int, b:Int)=a*b
//function that calculates area of a rectangle(length*width)
//function that calculates area of a circle(3.142*r*r)