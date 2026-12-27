package arfatect.mut.vlp.M3_mutable_array

object MutProg0199_VLP:
  def libV1(u: Int): Int = ((((u * 5) + 5) % 11) * 2) + 5
  def libRef(u: Int): Int = ((((((u * 5) + 5) % 11) * 2) + 5) + 3) - 3
  def libMut(u: Int): Int = (((((u * 5) + 5) % 11) * 2) + 5) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(55) + a(88) + k
    a(21) = s + 3
    s + a(21)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(126) = mid + (y * (-2)) + (-5)
    a(126) + a(21) + (a(22) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(128)(8)
    arr(55) = (x * 3) + 6
    arr(21) = 6
    arr(88) = x + 10
    arr(55) = arr(21) + 3
    arr(21) = arr(88) + 5
    arr(33) = 19
    arr(72) = 10
    arr(21) = arr(88) + 2
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
