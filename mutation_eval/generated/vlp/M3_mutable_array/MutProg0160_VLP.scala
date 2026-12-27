package arfatect.mut.vlp.M3_mutable_array

object MutProg0160_VLP:
  def libV1(u: Int): Int = if u > 20 then (u * (-2)) - 7 else (u * 3) + 3
  def libRef(u: Int): Int = ((if u > 20 then (u * (-2)) - 7 else (u * 3) + 3) + 3) - 3
  def libMut(u: Int): Int = (if u > 20 then (u * (-2)) - 7 else (u * 3) + 3) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(361) + a(279) + k
    a(369) = s + 6
    s + a(369)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(441) = mid + (y * (-2)) + 9
    a(441) + a(369) + (a(137) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(512)(7)
    arr(361) = (x * 3) + 4
    arr(369) = 14
    arr(279) = x + 8
    arr(361) = arr(369) + 6
    arr(369) = arr(279) + 4
    arr(454) = 9
    arr(362) = (-6)
    arr(369) = arr(279) + 3
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
