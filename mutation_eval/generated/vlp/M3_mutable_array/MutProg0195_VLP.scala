package arfatect.mut.vlp.M3_mutable_array

object MutProg0195_VLP:
  def libV1(u: Int): Int = if u < (-1) then u + 2 else if u < 6 then (u * 3) - 9 else (u / 2) + 4
  def libRef(u: Int): Int = ((if u < (-1) then u + 2 else if u < 6 then (u * 3) - 9 else (u / 2) + 4) + 9) - 9
  def libMut(u: Int): Int = (if u < (-1) then u + 2 else if u < 6 then (u * 3) - 9 else (u / 2) + 4) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(40) + a(111) + k
    a(18) = s + 1
    s + a(18)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(54) = mid + (y * 3) + 4
    a(54) + a(18) + (a(80) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(128)(7)
    arr(40) = (x * 2) + 4
    arr(18) = 9
    arr(111) = x + 3
    arr(40) = arr(18) + 6
    arr(18) = arr(111) + 2
    arr(72) = 3
    arr(91) = 9
    arr(18) = arr(111) + 3
    arr(4) = 2
    arr(127) = 15
    arr(18) = arr(111) + 2
    arr(68) = 19
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
