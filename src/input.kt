fun main(){
    print("what is your name?: ")
    var user_name: String? = readLine()
    println("how old are you?")
    var age = readLine()
    println("hello good afternoon $user_name, you are $age years old")
    //ask user for two numbers and display the sum
    println("enter first number: ")
    var num1 = readLine()!!.toInt()
    println("enter second number: ")
    var num2 = readLine()!!.toInt()
    var sum= num1 + num2
    println("sum is $sum")

}