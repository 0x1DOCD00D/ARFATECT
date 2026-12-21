package arfatect.mut.vlp.M3_mutable_array

object MutProg0175_VLP:
  def libV1(u: Int): Int = (((u + 7) * 3) / 2) - 6
  def libRef(u: Int): Int = (((((u + 7) * 3) / 2) - 6) + 6) - 6
  def libMut(u: Int): Int = ((((u + 7) * 3) / 2) - 6) + 3
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(1) + a(18) + k
    a(3) = s + 4
    s + a(3)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(91) = mid + (y * (-2)) + (-3)
    a(91) + a(3) + (a(65) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(128)((-1))
    arr(1) = (x * 2) + 5
    arr(3) = 11
    arr(18) = x + 10
    arr(1) = arr(3) + 3
    arr(3) = arr(18) + 2
    arr(110) = 11
    arr(84) = (-4)
    arr(3) = arr(18) + 1
    arr(17) = 19
    arr(78) = 0
    arr(3) = arr(18) + 3
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
