package arfatect.mut.vlp.M3_mutable_array

object MutProg0185_VLP:
  def libV1(u: Int): Int = (((u + 6) * 3) / 3) - 2
  def libRef(u: Int): Int = (((((u + 6) * 3) / 3) - 2) + 5) - 5
  def libMut(u: Int): Int = ((((u + 6) * 3) / 3) - 2) + (-2)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(736) + a(365) + k
    a(180) = s + 6
    s + a(180)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(949) = mid + (y * (-2)) + 7
    a(949) + a(180) + (a(163) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(1000)(9)
    arr(736) = (x * 3) + 4
    arr(180) = (-3)
    arr(365) = x + 3
    arr(736) = arr(180) + 2
    arr(180) = arr(365) + 4
    arr(896) = 5
    arr(399) = 19
    arr(180) = arr(365) + 2
    arr(591) = 2
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
