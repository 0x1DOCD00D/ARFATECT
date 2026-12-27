package arfatect.mut.vlp.M3_mutable_array

object MutProg0157_VLP:
  def libV1(u: Int): Int = ((((u * 2) + 10) % 9) * 4) + (-5)
  def libRef(u: Int): Int = ((((((u * 2) + 10) % 9) * 4) + (-5)) + 7) - 7
  def libMut(u: Int): Int = (((((u * 2) + 10) % 9) * 4) + (-5)) + 3
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(423) + a(473) + k
    a(603) = s + 7
    s + a(603)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(145) = mid + (y * 3) + (-2)
    a(145) + a(603) + (a(322) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(1000)((-3))
    arr(423) = (x * 2) + 7
    arr(603) = 13
    arr(473) = x + 4
    arr(423) = arr(603) + 1
    arr(603) = arr(473) + 2
    arr(598) = (-4)
    arr(710) = 2
    arr(603) = arr(473) + 5
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
