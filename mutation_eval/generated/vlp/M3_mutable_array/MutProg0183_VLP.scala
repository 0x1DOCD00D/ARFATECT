package arfatect.mut.vlp.M3_mutable_array

object MutProg0183_VLP:
  def libV1(u: Int): Int = if u > 10 then (u * (-2)) - 3 else (u * 1) + 3
  def libRef(u: Int): Int = ((if u > 10 then (u * (-2)) - 3 else (u * 1) + 3) + 7) - 7
  def libMut(u: Int): Int = (if u > 10 then (u * (-2)) - 3 else (u * 1) + 3) + 3
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(94) + a(87) + k
    a(43) = s + 5
    s + a(43)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(48) = mid + (y * 3) + 2
    a(48) + a(43) + (a(108) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(128)((-3))
    arr(94) = (x * 2) + 1
    arr(43) = 2
    arr(87) = x + 4
    arr(94) = arr(43) + 4
    arr(43) = arr(87) + 4
    arr(1) = 9
    arr(45) = 0
    arr(43) = arr(87) + 3
    arr(90) = 19
    arr(25) = 17
    arr(43) = arr(87) + 5
    arr(31) = (-6)
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
