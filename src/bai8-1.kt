fun main(args: Array<String>) {
    // nhập chuỗi từ bàn phím
    println("Nhập tên: ")
    var ten: String? = readLine()
    println("Tên bạn vừa nhập là: "+ten)
    // nhập số từ bàn phím
    var a: Int = 0
    println("Mời bạn nhập vào 1 số nguyên: ")
    var s: String? = readLine()
    if (s!=null)
        {
            a = s.toInt()
            println(a)
            println(a::class.java.typeName)
        }
    println(a)
}