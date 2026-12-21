package arfatect.mut.vlp.M3_mutable_array

object MutProg0178_VLP:
  def libV1(u: Int): Int = if u > 10 then (u * (-2)) - 10 else (u * 2) + 4
  def libRef(u: Int): Int = ((if u > 10 then (u * (-2)) - 10 else (u * 2) + 4) + 3) - 3
  def libMut(u: Int): Int = (if u > 10 then (u * (-2)) - 10 else (u * 2) + 4) + 3
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(13) + a(1) + k
    a(21) = s + 4
    s + a(21)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(11) = mid + (y * 2) + (-2)
    a(11) + a(21) + (a(7) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(32)(8)
    arr(13) = (x * 3) + 1
    arr(21) = (-2)
    arr(1) = x + 4
    arr(13) = arr(21) + 2
    arr(21) = arr(1) + 2
    arr(27) = 2
    arr(28) = 0
    arr(21) = arr(1) + 5
    arr(16) = 6
    arr(23) = 15
    arr(21) = arr(1) + 3
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
