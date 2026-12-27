package arfatect.mut.vlp.M3_mutable_array

object MutProg0162_VLP:
  def libV1(u: Int): Int = if u < 1 then u + 7 else if u < 8 then (u * 2) - 7 else (u / 4) + 11
  def libRef(u: Int): Int = ((if u < 1 then u + 7 else if u < 8 then (u * 2) - 7 else (u / 4) + 11) + 5) - 5
  def libMut(u: Int): Int = (if u < 1 then u + 7 else if u < 8 then (u * 2) - 7 else (u / 4) + 11) + 4
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(27) + a(29) + k
    a(1) = s + 5
    s + a(1)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(13) = mid + (y * 3) + (-3)
    a(13) + a(1) + (a(18) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(32)((-1))
    arr(27) = (x * 2) + 6
    arr(1) = 13
    arr(29) = x + 11
    arr(27) = arr(1) + 4
    arr(1) = arr(29) + 5
    arr(6) = 18
    arr(19) = (-2)
    arr(1) = arr(29) + 1
    arr(9) = (-7)
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
