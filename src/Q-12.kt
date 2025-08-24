class Student(val name: String, val age: Int){
    fun printInfo(){
        println("Name : $name")
        println("Age : $age")
    }
}

fun main() {
    val s1 = Student("Dhruv",19)
    s1.printInfo()
}