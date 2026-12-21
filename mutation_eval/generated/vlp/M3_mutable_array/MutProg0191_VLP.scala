package arfatect.mut.vlp.M3_mutable_array

object MutProg0191_VLP:
  def libV1(u: Int): Int = (((u + 12) * 5) / 2) - (-4)
  def libRef(u: Int): Int = (((((u + 12) * 5) / 2) - (-4)) + 6) - 6
  def libMut(u: Int): Int = ((((u + 12) * 5) / 2) - (-4)) + 1
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(93) + a(106) + k
    a(26) = s + 6
    s + a(26)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(39) = mid + (y * 2) + 9
    a(39) + a(26) + (a(14) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(128)(1)
    arr(93) = (x * 3) + 2
    arr(26) = (-5)
    arr(106) = x + 9
    arr(93) = arr(26) + 4
    arr(26) = arr(106) + 3
    arr(121) = 3
    arr(110) = 4
    arr(26) = arr(106) + 5
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
