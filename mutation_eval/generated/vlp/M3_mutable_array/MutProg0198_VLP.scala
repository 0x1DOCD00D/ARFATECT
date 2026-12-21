package arfatect.mut.vlp.M3_mutable_array

object MutProg0198_VLP:
  def libV1(u: Int): Int = if u < 2 then u + 7 else if u < 17 then (u * 2) - 3 else (u / 2) + 13
  def libRef(u: Int): Int = ((if u < 2 then u + 7 else if u < 17 then (u * 2) - 3 else (u / 2) + 13) + 3) - 3
  def libMut(u: Int): Int = (if u < 2 then u + 7 else if u < 17 then (u * 2) - 3 else (u / 2) + 13) + (-2)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(28) + a(27) + k
    a(9) = s + 1
    s + a(9)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(26) = mid + (y * 3) + 6
    a(26) + a(9) + (a(20) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(32)((-1))
    arr(28) = (x * 3) + 1
    arr(9) = (-4)
    arr(27) = x + 10
    arr(28) = arr(9) + 3
    arr(9) = arr(27) + 4
    arr(25) = (-3)
    arr(11) = (-9)
    arr(9) = arr(27) + 5
    arr(12) = 7
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
