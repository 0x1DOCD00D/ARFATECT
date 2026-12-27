package arfatect.mut.vlp.M3_mutable_array

object MutProg0163_VLP:
  def libV1(u: Int): Int = (((u + 9) * 3) / 2) - 4
  def libRef(u: Int): Int = (((((u + 9) * 3) / 2) - 4) + 2) - 2
  def libMut(u: Int): Int = ((((u + 9) * 3) / 2) - 4) + (-2)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(97) + a(104) + k
    a(119) = s + 3
    s + a(119)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(90) = mid + (y * 2) + 7
    a(90) + a(119) + (a(63) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(128)(8)
    arr(97) = (x * 2) + 7
    arr(119) = 4
    arr(104) = x + 3
    arr(97) = arr(119) + 3
    arr(119) = arr(104) + 5
    arr(122) = 2
    arr(85) = 1
    arr(119) = arr(104) + 5
    arr(86) = (-4)
    arr(98) = 7
    arr(119) = arr(104) + 1
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
