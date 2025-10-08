import kotlin.math.PI
import kotlin.math.pow

fun main(args: Array<String>) {
    var r: Double = 0.0
    println("Nhập bán kính r của đường tròn: ")
    var s: String? = readLine()
    if (s!=null)
    {
        r = s.toDouble() // ép kiểu
        println("Chu vi hình tròn là: " + 2* PI*r)
        println("Diện tích hình tròn là: " + PI*r.pow(2))
    }
}