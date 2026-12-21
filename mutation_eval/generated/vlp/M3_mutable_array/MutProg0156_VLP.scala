package arfatect.mut.vlp.M3_mutable_array

object MutProg0156_VLP:
  def libV1(u: Int): Int = ((((u * 3) + 1) % 7) * 2) + (-3)
  def libRef(u: Int): Int = ((((((u * 3) + 1) % 7) * 2) + (-3)) + 2) - 2
  def libMut(u: Int): Int = (((((u * 3) + 1) % 7) * 2) + (-3)) + 3
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(281) + a(223) + k
    a(455) = s + 5
    s + a(455)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(159) = mid + (y * 2) + 6
    a(159) + a(455) + (a(185) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(512)(8)
    arr(281) = (x * 3) + 2
    arr(455) = (-2)
    arr(223) = x + 11
    arr(281) = arr(455) + 1
    arr(455) = arr(223) + 5
    arr(371) = 17
    arr(133) = (-9)
    arr(455) = arr(223) + 5
    arr(269) = 10
    arr(39) = 14
    arr(455) = arr(223) + 5
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
