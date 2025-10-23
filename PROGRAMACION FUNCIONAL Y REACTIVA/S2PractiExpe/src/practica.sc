val nums: List[Int] = List(23,45,12,30,58,45)
val avg: Double = nums.sum.toDouble / nums.size
val contMenores: Int = nums.filter(_ < avg).size
val contMayores: Int = nums.filter(_ >= avg).size
val num : Int = 5
var factorial: Int = (1 to num).product

