package arfatect.mut.vlp.M3_mutable_array

object MutProg0154_VLP:
  def libV1(u: Int): Int = if u > 12 then (u * 3) - 8 else (u * 1) + 6
  def libRef(u: Int): Int = ((if u > 12 then (u * 3) - 8 else (u * 1) + 6) + 4) - 4
  def libMut(u: Int): Int = (if u > 12 then (u * 3) - 8 else (u * 1) + 6) + 3
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(14) + a(30) + k
    a(28) = s + 3
    s + a(28)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(15) = mid + (y * 3) + 3
    a(15) + a(28) + (a(4) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(32)(4)
    arr(14) = (x * 3) + 4
    arr(28) = 8
    arr(30) = x + 10
    arr(14) = arr(28) + 3
    arr(28) = arr(30) + 1
    arr(26) = 2
    arr(25) = (-4)
    arr(28) = arr(30) + 5
    arr(21) = 5
    arr(18) = (-8)
    arr(28) = arr(30) + 1
    arr(29) = 4
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
