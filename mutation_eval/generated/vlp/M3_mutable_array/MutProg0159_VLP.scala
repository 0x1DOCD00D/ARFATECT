package arfatect.mut.vlp.M3_mutable_array

object MutProg0159_VLP:
  def libV1(u: Int): Int = ((((u * 3) + 2) % 9) * 4) + 3
  def libRef(u: Int): Int = ((((((u * 3) + 2) % 9) * 4) + 3) + 6) - 6
  def libMut(u: Int): Int = (((((u * 3) + 2) % 9) * 4) + 3) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(115) + a(70) + k
    a(5) = s + 8
    s + a(5)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(102) = mid + (y * 2) + 0
    a(102) + a(5) + (a(110) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(128)((-1))
    arr(115) = (x * 3) + 1
    arr(5) = 11
    arr(70) = x + 8
    arr(115) = arr(5) + 6
    arr(5) = arr(70) + 5
    arr(72) = 15
    arr(109) = 19
    arr(5) = arr(70) + 1
    arr(121) = 12
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
