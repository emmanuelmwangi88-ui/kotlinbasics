data class user(val name:String,val age:Int,val email:String){
    fun info(){
        println("username is $name age is $age years old email is $email")
    }

}
fun main(){
    //create an object
    val user1=user(name="Lyon",age=17,email="lyon88@gmail.com")
    println(user1)
    user1.info()
    //copy()
    val user2=user1.copy(name="cate",email="cate@gmail.com")
    println(user2)
    user2.info()
}