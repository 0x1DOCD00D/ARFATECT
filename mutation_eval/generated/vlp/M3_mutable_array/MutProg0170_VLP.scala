package arfatect.mut.vlp.M3_mutable_array

object MutProg0170_VLP:
  def libV1(u: Int): Int = ((((u * 3) + 3) % 11) * 2) + 6
  def libRef(u: Int): Int = ((((((u * 3) + 3) % 11) * 2) + 6) + 2) - 2
  def libMut(u: Int): Int = (((((u * 3) + 3) % 11) * 2) + 6) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(19) + a(10) + k
    a(12) = s + 5
    s + a(12)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(17) = mid + (y * (-2)) + (-2)
    a(17) + a(12) + (a(18) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(32)(1)
    arr(19) = (x * 3) + 7
    arr(12) = 3
    arr(10) = x + 8
    arr(19) = arr(12) + 5
    arr(12) = arr(10) + 4
    arr(11) = 3
    arr(9) = 9
    arr(12) = arr(10) + 1
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
