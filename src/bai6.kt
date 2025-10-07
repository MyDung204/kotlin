fun main(args: Array<String>) {
    // gán bằng
    var x = 8 // khai báo tắt
    println("Kiểu giá trị của x là: "+ x::class.java.typeName)
    println("x = " + x)
    // gán cộng bằng
    //x = x + 5
//    x+=5
//    println("x = "+x)
    // gán trừ bằng
//    x-=5
//    println("x = "+x)
    // gán nhân bằng
//    x*=5
//    println("x= "+x)
    // gán chia
//    x/=5
//    println("x = "+x)
//    // chia dư bằng
    x%=5
    println("x = "+x)
}