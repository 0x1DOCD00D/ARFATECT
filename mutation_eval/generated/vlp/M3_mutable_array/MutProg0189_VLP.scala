package arfatect.mut.vlp.M3_mutable_array

object MutProg0189_VLP:
  def libV1(u: Int): Int = if u < 0 then u + 2 else if u < 14 then (u * 3) - 2 else (u / 4) + 10
  def libRef(u: Int): Int = ((if u < 0 then u + 2 else if u < 14 then (u * 3) - 2 else (u / 4) + 10) + 2) - 2
  def libMut(u: Int): Int = (if u < 0 then u + 2 else if u < 14 then (u * 3) - 2 else (u / 4) + 10) + 4
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(783) + a(218) + k
    a(980) = s + 7
    s + a(980)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(763) = mid + (y * 3) + (-4)
    a(763) + a(980) + (a(307) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(1000)(5)
    arr(783) = (x * 2) + 5
    arr(980) = (-2)
    arr(218) = x + 2
    arr(783) = arr(980) + 1
    arr(980) = arr(218) + 5
    arr(913) = 11
    arr(457) = 18
    arr(980) = arr(218) + 5
    arr(995) = 19
    arr(239) = 4
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
