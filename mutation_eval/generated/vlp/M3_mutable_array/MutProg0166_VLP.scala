package arfatect.mut.vlp.M3_mutable_array

object MutProg0166_VLP:
  def libV1(u: Int): Int = if u < 4 then u + 2 else if u < 21 then (u * 3) - 2 else (u / 2) + 6
  def libRef(u: Int): Int = ((if u < 4 then u + 2 else if u < 21 then (u * 3) - 2 else (u / 2) + 6) + 3) - 3
  def libMut(u: Int): Int = (if u < 4 then u + 2 else if u < 21 then (u * 3) - 2 else (u / 2) + 6) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(4) + a(27) + k
    a(29) = s + 3
    s + a(29)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(18) = mid + (y * (-2)) + (-4)
    a(18) + a(29) + (a(25) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(32)(1)
    arr(4) = (x * 2) + 2
    arr(29) = 13
    arr(27) = x + 11
    arr(4) = arr(29) + 4
    arr(29) = arr(27) + 2
    arr(9) = (-9)
    arr(16) = 1
    arr(29) = arr(27) + 4
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
