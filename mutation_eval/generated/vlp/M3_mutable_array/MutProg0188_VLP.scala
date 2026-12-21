package arfatect.mut.vlp.M3_mutable_array

object MutProg0188_VLP:
  def libV1(u: Int): Int = ((((u * 2) + 10) % 11) * 4) + 6
  def libRef(u: Int): Int = ((((((u * 2) + 10) % 11) * 4) + 6) + 5) - 5
  def libMut(u: Int): Int = (((((u * 2) + 10) % 11) * 4) + 6) + 3
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(136) + a(451) + k
    a(0) = s + 1
    s + a(0)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(510) = mid + (y * 3) + 6
    a(510) + a(0) + (a(161) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(512)(4)
    arr(136) = (x * 2) + 1
    arr(0) = 7
    arr(451) = x + 11
    arr(136) = arr(0) + 6
    arr(0) = arr(451) + 5
    arr(225) = (-8)
    arr(20) = 11
    arr(0) = arr(451) + 2
    arr(337) = (-8)
    arr(500) = (-2)
    arr(0) = arr(451) + 1
    arr(302) = (-1)
    arr(437) = (-1)
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
