package arfatect.mut.vlp.M3_mutable_array

object MutProg0182_VLP:
  def libV1(u: Int): Int = (((u + 12) * 3) / 2) - 5
  def libRef(u: Int): Int = (((((u + 12) * 3) / 2) - 5) + 7) - 7
  def libMut(u: Int): Int = ((((u + 12) * 3) / 2) - 5) + 3
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(10) + a(1) + k
    a(11) = s + 4
    s + a(11)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(30) = mid + (y * 2) + 7
    a(30) + a(11) + (a(15) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(32)(2)
    arr(10) = (x * 2) + 2
    arr(11) = 14
    arr(1) = x + 2
    arr(10) = arr(11) + 2
    arr(11) = arr(1) + 1
    arr(9) = 5
    arr(21) = (-7)
    arr(11) = arr(1) + 4
    arr(2) = (-4)
    arr(22) = 3
    arr(11) = arr(1) + 3
    arr(6) = (-6)
    arr(2) = 10
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
