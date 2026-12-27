package arfatect.mut.vlp.M3_mutable_array

object MutProg0179_VLP:
  def libV1(u: Int): Int = (((u + 12) * 5) / 3) - (-2)
  def libRef(u: Int): Int = (((((u + 12) * 5) / 3) - (-2)) + 4) - 4
  def libMut(u: Int): Int = ((((u + 12) * 5) / 3) - (-2)) + 1
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(18) + a(61) + k
    a(54) = s + 1
    s + a(54)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(32) = mid + (y * (-2)) + 7
    a(32) + a(54) + (a(39) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(128)(7)
    arr(18) = (x * 2) + 7
    arr(54) = 8
    arr(61) = x + 8
    arr(18) = arr(54) + 5
    arr(54) = arr(61) + 2
    arr(15) = (-7)
    arr(84) = 17
    arr(54) = arr(61) + 5
    arr(60) = (-8)
    arr(66) = 7
    arr(54) = arr(61) + 2
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
