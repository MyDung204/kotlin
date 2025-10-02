fun main(args: Array<String>) {
    // khởi tạo biến
    var soa: Int = 65
    var sob: Short = 5
    println("Giá trị của số a là: " + soa)
    println("Giá trị của số a là: $soa" )
    // khai báo biến
    var soc: Int
    var sod: Short

    // đặt tên biến
    var diemToan:Float
    var diemVan: Float
    var giaThuocTay: Double
    var biến: Int
    var Shopbánhàng: Float
    //khai báo số thực
    var y: kotlin.Double=8.5
    var z = 10.75
    println("Kiểu loại của y là: "+ (y::class.java.typeName))
    println("Kiểu loại của z là: "+ (z::class.java.typeName))

    var k: Float =7.5f
    println("Kiểu loại của k là: "+ (k::class.java.typeName))

    // khai báo số nguyên
    var soe: Int=13
    var sof =13
    println("Kiểu loại của e là: "+ (soe::class.java.typeName))
    println("Kiểu loại của f là: "+ (sof::class.java.typeName))

    // kiểu long
    var sog: Long= 50000L
    var soh =13
    println("Kiểu loại của g là: "+ (sog::class.java.typeName))
    println("Kiểu loại của h là: "+ (soh::class.java.typeName))
    // kiểu short
    var soi: Short=32767
    // khai báo ký tự
    var kytu: Char= '1'
    // khai báo kiểu chuỗi
    var str1: String="Hôm nay em học buổi 3"
    var str2: String="a"
    var str3 ="em tự học"
    println("Kiểu loại của str3 là: "+ (str3::class.java.typeName))
    // khai báo đoạn
    var str4 = """
        Thân em vừa trắng lại vừa tròn
        Bảy nổi ba chìn với nước non
    """
    println(str4)

    // khai báo bool
    var check: Boolean=false
    var check2: Boolean=true
    println(check2)

    // khai báo array
    var mangSoThuc: FloatArray = floatArrayOf(0.5f,5.8f,7.5f)
    var mangKyTu: CharArray=charArrayOf('a','b','c')

    //khai báo hằng
    val nhietDoSoi: Int=100
    val nhietDoDong: Int=0
    val nhietDoNongChay = 1000



}
