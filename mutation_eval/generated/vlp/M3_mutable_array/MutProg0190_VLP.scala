package arfatect.mut.vlp.M3_mutable_array

object MutProg0190_VLP:
  def libV1(u: Int): Int = (((u + 3) * 5) / 3) - (-5)
  def libRef(u: Int): Int = (((((u + 3) * 5) / 3) - (-5)) + 2) - 2
  def libMut(u: Int): Int = ((((u + 3) * 5) / 3) - (-5)) + 1
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(28) + a(15) + k
    a(2) = s + 3
    s + a(2)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(23) = mid + (y * 3) + 9
    a(23) + a(2) + (a(13) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(32)(1)
    arr(28) = (x * 3) + 5
    arr(2) = 4
    arr(15) = x + 11
    arr(28) = arr(2) + 3
    arr(2) = arr(15) + 5
    arr(11) = 7
    arr(24) = 10
    arr(2) = arr(15) + 5
    arr(25) = (-9)
    arr(19) = 11
    arr(2) = arr(15) + 2
    arr(20) = 12
    arr(27) = 10
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
