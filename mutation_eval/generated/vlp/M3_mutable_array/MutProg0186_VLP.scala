package arfatect.mut.vlp.M3_mutable_array

object MutProg0186_VLP:
  def libV1(u: Int): Int = (((u + 13) * 5) / 3) - 4
  def libRef(u: Int): Int = (((((u + 13) * 5) / 3) - 4) + 7) - 7
  def libMut(u: Int): Int = ((((u + 13) * 5) / 3) - 4) + (-2)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(2) + a(25) + k
    a(29) = s + 5
    s + a(29)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(18) = mid + (y * 2) + 9
    a(18) + a(29) + (a(9) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(32)((-3))
    arr(2) = (x * 2) + 7
    arr(29) = 7
    arr(25) = x + 9
    arr(2) = arr(29) + 5
    arr(29) = arr(25) + 3
    arr(24) = (-8)
    arr(11) = 3
    arr(29) = arr(25) + 2
    arr(23) = 19
    arr(27) = (-7)
    arr(29) = arr(25) + 3
    arr(5) = (-4)
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
