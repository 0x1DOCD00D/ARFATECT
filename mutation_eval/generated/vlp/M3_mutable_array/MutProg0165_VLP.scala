package arfatect.mut.vlp.M3_mutable_array

object MutProg0165_VLP:
  def libV1(u: Int): Int = ((((u * 3) + 7) % 5) * 2) + (-5)
  def libRef(u: Int): Int = ((((((u * 3) + 7) % 5) * 2) + (-5)) + 9) - 9
  def libMut(u: Int): Int = (((((u * 3) + 7) % 5) * 2) + (-5)) + 3
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(966) + a(416) + k
    a(995) = s + 3
    s + a(995)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(123) = mid + (y * (-2)) + 6
    a(123) + a(995) + (a(949) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(1000)(8)
    arr(966) = (x * 2) + 7
    arr(995) = 0
    arr(416) = x + 6
    arr(966) = arr(995) + 1
    arr(995) = arr(416) + 2
    arr(568) = (-4)
    arr(743) = (-9)
    arr(995) = arr(416) + 1
    arr(201) = (-2)
    arr(410) = 3
    arr(995) = arr(416) + 4
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
