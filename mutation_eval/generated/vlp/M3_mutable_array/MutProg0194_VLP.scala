package arfatect.mut.vlp.M3_mutable_array

object MutProg0194_VLP:
  def libV1(u: Int): Int = if u > 7 then (u * 2) - 12 else (u * 2) + 4
  def libRef(u: Int): Int = ((if u > 7 then (u * 2) - 12 else (u * 2) + 4) + 8) - 8
  def libMut(u: Int): Int = (if u > 7 then (u * 2) - 12 else (u * 2) + 4) + (-2)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(25) + a(29) + k
    a(16) = s + 5
    s + a(16)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(18) = mid + (y * 2) + 5
    a(18) + a(16) + (a(23) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(32)(1)
    arr(25) = (x * 3) + 1
    arr(16) = 6
    arr(29) = x + 10
    arr(25) = arr(16) + 5
    arr(16) = arr(29) + 4
    arr(30) = (-8)
    arr(31) = (-9)
    arr(16) = arr(29) + 1
    arr(20) = 5
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
