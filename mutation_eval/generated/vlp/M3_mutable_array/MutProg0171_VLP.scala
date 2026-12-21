package arfatect.mut.vlp.M3_mutable_array

object MutProg0171_VLP:
  def libV1(u: Int): Int = ((((u * 2) + 4) % 11) * 2) + 0
  def libRef(u: Int): Int = ((((((u * 2) + 4) % 11) * 2) + 0) + 3) - 3
  def libMut(u: Int): Int = (((((u * 2) + 4) % 11) * 2) + 0) + 3
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(61) + a(98) + k
    a(70) = s + 8
    s + a(70)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(19) = mid + (y * (-2)) + (-3)
    a(19) + a(70) + (a(38) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(128)((-4))
    arr(61) = (x * 3) + 6
    arr(70) = 0
    arr(98) = x + 8
    arr(61) = arr(70) + 3
    arr(70) = arr(98) + 4
    arr(81) = 7
    arr(91) = 17
    arr(70) = arr(98) + 3
    arr(16) = 12
    arr(113) = (-9)
    arr(70) = arr(98) + 2
    arr(118) = (-7)
    arr(50) = 2
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
