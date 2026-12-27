package arfatect.mut.vlp.M3_mutable_array

object MutProg0169_VLP:
  def libV1(u: Int): Int = if u > 21 then (u * 3) - 12 else (u * 3) + 10
  def libRef(u: Int): Int = ((if u > 21 then (u * 3) - 12 else (u * 3) + 10) + 9) - 9
  def libMut(u: Int): Int = (if u > 21 then (u * 3) - 12 else (u * 3) + 10) + (-2)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(72) + a(510) + k
    a(678) = s + 5
    s + a(678)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(187) = mid + (y * 3) + 5
    a(187) + a(678) + (a(360) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(1000)(3)
    arr(72) = (x * 3) + 2
    arr(678) = (-6)
    arr(510) = x + 5
    arr(72) = arr(678) + 4
    arr(678) = arr(510) + 2
    arr(462) = 7
    arr(366) = (-3)
    arr(678) = arr(510) + 3
    arr(361) = 15
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
