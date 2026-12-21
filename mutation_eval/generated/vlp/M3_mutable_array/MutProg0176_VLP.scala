package arfatect.mut.vlp.M3_mutable_array

object MutProg0176_VLP:
  def libV1(u: Int): Int = if u > 22 then (u * 3) - 1 else (u * 2) + 5
  def libRef(u: Int): Int = ((if u > 22 then (u * 3) - 1 else (u * 2) + 5) + 5) - 5
  def libMut(u: Int): Int = (if u > 22 then (u * 3) - 1 else (u * 2) + 5) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(38) + a(82) + k
    a(200) = s + 6
    s + a(200)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(346) = mid + (y * 2) + 9
    a(346) + a(200) + (a(334) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(512)((-2))
    arr(38) = (x * 2) + 5
    arr(200) = 14
    arr(82) = x + 3
    arr(38) = arr(200) + 3
    arr(200) = arr(82) + 1
    arr(277) = 3
    arr(190) = 5
    arr(200) = arr(82) + 4
    arr(25) = 1
    arr(90) = (-3)
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
