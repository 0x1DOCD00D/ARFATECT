package arfatect.mut.vlp.M3_mutable_array

object MutProg0150_VLP:
  def libV1(u: Int): Int = if u < 6 then u + 7 else if u < 14 then (u * 2) - 1 else (u / 3) + 6
  def libRef(u: Int): Int = ((if u < 6 then u + 7 else if u < 14 then (u * 2) - 1 else (u / 3) + 6) + 6) - 6
  def libMut(u: Int): Int = (if u < 6 then u + 7 else if u < 14 then (u * 2) - 1 else (u / 3) + 6) + 4
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(11) + a(20) + k
    a(19) = s + 3
    s + a(19)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(12) = mid + (y * (-2)) + (-4)
    a(12) + a(19) + (a(27) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(32)(7)
    arr(11) = (x * 3) + 4
    arr(19) = 2
    arr(20) = x + 5
    arr(11) = arr(19) + 1
    arr(19) = arr(20) + 4
    arr(0) = (-4)
    arr(30) = 12
    arr(19) = arr(20) + 2
    arr(8) = 4
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
