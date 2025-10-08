import kotlin.math.pow

fun main(args: Array<String>) {
//    var chieuCao: Float =0f
//    var canNang: Float = 0f
//    var BMI: Float = 0f
//    var s: String?
//    println("Mời nhập vào chiều cao")
//    s=readLine()
//    if (s!=null)
//    {
//        chieuCao=s.toFloat()

    // thử cách ngắn hơn
    println("Mời nhập chiều cao: ")
    var chieuCao: Float? =readLine()?.toFloat()
    println("Mời nhập cân nặng: ")
    var canNang: Float? =readLine()?.toFloat()
    var BMI: Float=0f
    if (chieuCao!=null && canNang!=null)
    {
        println("Chiều cao bạn vừa nhập là: "+chieuCao)
        println("Cân nặng bạn vừa nhập là: "+canNang)
        // tính BMI
        BMI=canNang/(chieuCao.pow(2))
        println("BMI của bạn là $BMI")
        if (BMI <15)
            println("Quá gầy")
        else if (BMI >=15 && BMI <16)
            println("Gầy")
        else if (BMI >=16 && BMI <18.5)
            println("Hơi gầy")
        else if (BMI >=18.5 && BMI <25)
            println("Bình thường")
        else if (BMI >=25 && BMI <30)
            println("Hơi béo")
        else if (BMI >=30 && BMI <35)
            println("Béo")
    }
}