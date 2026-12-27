package arfatect.mut.vlp.M3_mutable_array

object MutProg0153_VLP:
  def libV1(u: Int): Int = if u > 6 then (u * 3) - 13 else (u * 2) + 6
  def libRef(u: Int): Int = ((if u > 6 then (u * 3) - 13 else (u * 2) + 6) + 9) - 9
  def libMut(u: Int): Int = (if u > 6 then (u * 3) - 13 else (u * 2) + 6) + (-2)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(640) + a(86) + k
    a(266) = s + 1
    s + a(266)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(932) = mid + (y * (-2)) + 3
    a(932) + a(266) + (a(240) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(1000)((-1))
    arr(640) = (x * 3) + 7
    arr(266) = 8
    arr(86) = x + 8
    arr(640) = arr(266) + 5
    arr(266) = arr(86) + 1
    arr(893) = 19
    arr(475) = 10
    arr(266) = arr(86) + 1
    arr(110) = (-9)
    arr(995) = 11
    arr(266) = arr(86) + 1
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
