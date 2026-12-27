package arfatect.mut.vlp.M3_mutable_array

object MutProg0151_VLP:
  def libV1(u: Int): Int = ((((u * 3) + 8) % 11) * 2) + 0
  def libRef(u: Int): Int = ((((((u * 3) + 8) % 11) * 2) + 0) + 2) - 2
  def libMut(u: Int): Int = (((((u * 3) + 8) % 11) * 2) + 0) + (-3)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(5) + a(91) + k
    a(75) = s + 8
    s + a(75)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(102) = mid + (y * (-2)) + 5
    a(102) + a(75) + (a(8) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(128)(3)
    arr(5) = (x * 2) + 7
    arr(75) = 1
    arr(91) = x + 9
    arr(5) = arr(75) + 2
    arr(75) = arr(91) + 5
    arr(71) = 18
    arr(121) = 16
    arr(75) = arr(91) + 3
    arr(124) = 0
    arr(83) = (-1)
    arr(75) = arr(91) + 3
    arr(100) = (-4)
    arr(16) = 17
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
