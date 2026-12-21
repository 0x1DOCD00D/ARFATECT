package arfatect.mut.vlp.M3_mutable_array

object MutProg0158_VLP:
  def libV1(u: Int): Int = if u > 17 then (u * 3) - 2 else (u * 2) + 2
  def libRef(u: Int): Int = ((if u > 17 then (u * 3) - 2 else (u * 2) + 2) + 4) - 4
  def libMut(u: Int): Int = (if u > 17 then (u * 3) - 2 else (u * 2) + 2) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(5) + a(27) + k
    a(15) = s + 6
    s + a(15)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(31) = mid + (y * (-2)) + 7
    a(31) + a(15) + (a(9) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(32)(2)
    arr(5) = (x * 3) + 6
    arr(15) = (-1)
    arr(27) = x + 11
    arr(5) = arr(15) + 1
    arr(15) = arr(27) + 5
    arr(19) = 19
    arr(11) = 13
    arr(15) = arr(27) + 2
    arr(6) = 1
    arr(25) = 12
    arr(15) = arr(27) + 2
    arr(21) = 7
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
