package arfatect.mut.vlp.M3_mutable_array

object MutProg0168_VLP:
  def libV1(u: Int): Int = (((u + 14) * 4) / 3) - (-5)
  def libRef(u: Int): Int = (((((u + 14) * 4) / 3) - (-5)) + 7) - 7
  def libMut(u: Int): Int = ((((u + 14) * 4) / 3) - (-5)) + (-2)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(493) + a(268) + k
    a(437) = s + 3
    s + a(437)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(278) = mid + (y * 2) + 3
    a(278) + a(437) + (a(340) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(512)(8)
    arr(493) = (x * 2) + 6
    arr(437) = 2
    arr(268) = x + 8
    arr(493) = arr(437) + 1
    arr(437) = arr(268) + 1
    arr(134) = 11
    arr(92) = 3
    arr(437) = arr(268) + 1
    arr(333) = (-7)
    arr(432) = 9
    arr(437) = arr(268) + 4
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
