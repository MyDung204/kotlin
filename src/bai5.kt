fun main(args: Array<String>) {
    var a = 10 // khai báo tắt , tự động nhận kiểu int
    var b = 3 // khai báo tắt , tự động nhận kiểu int
    println(a::class.java.typeName)
    println(b::class.java.typeName)
    //phép cộng
    println("Cách 1 a + b ="+(a+b))
    println("Cách 2 a + b ="+ (a.plus(b)))
    // phép trừ
    println("Cách 1 a - b ="+(a-b))
    println("Cách 2 a - b ="+(a.minus(b)))
    // phép nhân
    println("Cách 1 a*b = "+ (a*b))
    println("Cách 2 a*b = "+(a.times(b)))
    // phép chia
    println("Cách 1 a/b ="+(a/b)) // 10:3 =
    println("Các 2 a/b ="+(a.div(b)))
    // ép kiểu
    var kq: Float = a.toFloat()/b
    println("a/b ="+kq)
    // phép chia lấy dư rem
    println("Cách 1 a%b = "+(a%b))
    println("Cách 2 a%b ="+(a.rem(b)))

    // toán tử tiền tố 1 ngôi
    var x : Float = 9.2f
    // - trừ một ngôi (đầu dấu)
    var y = x.unaryMinus()
    println("x = "+ x)
    println("y = "+ y)
    // cộng 1 ngôi
    var z =y.unaryPlus()
    println("z = " + z)

}