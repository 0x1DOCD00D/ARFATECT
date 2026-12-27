package arfatect.mut.vlp.M3_mutable_array

object MutProg0173_VLP:
  def libV1(u: Int): Int = if u < 1 then u + 10 else if u < 15 then (u * 3) - 9 else (u / 4) + 5
  def libRef(u: Int): Int = ((if u < 1 then u + 10 else if u < 15 then (u * 3) - 9 else (u / 4) + 5) + 7) - 7
  def libMut(u: Int): Int = (if u < 1 then u + 10 else if u < 15 then (u * 3) - 9 else (u / 4) + 5) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(898) + a(642) + k
    a(527) = s + 1
    s + a(527)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(974) = mid + (y * (-2)) + 0
    a(974) + a(527) + (a(414) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(1000)(6)
    arr(898) = (x * 3) + 2
    arr(527) = (-3)
    arr(642) = x + 11
    arr(898) = arr(527) + 4
    arr(527) = arr(642) + 4
    arr(945) = 19
    arr(360) = (-8)
    arr(527) = arr(642) + 5
    arr(911) = 6
    arr(741) = 10
    arr(527) = arr(642) + 4
    arr(67) = 9
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
