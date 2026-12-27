package arfatect.mut.vlp.M3_mutable_array

object MutProg0187_VLP:
  def libV1(u: Int): Int = if u < 2 then u + 5 else if u < 20 then (u * 2) - 4 else (u / 3) + 13
  def libRef(u: Int): Int = ((if u < 2 then u + 5 else if u < 20 then (u * 2) - 4 else (u / 3) + 13) + 9) - 9
  def libMut(u: Int): Int = (if u < 2 then u + 5 else if u < 20 then (u * 2) - 4 else (u / 3) + 13) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(125) + a(50) + k
    a(58) = s + 4
    s + a(58)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(9) = mid + (y * 2) + 4
    a(9) + a(58) + (a(29) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(128)(9)
    arr(125) = (x * 2) + 2
    arr(58) = (-3)
    arr(50) = x + 3
    arr(125) = arr(58) + 6
    arr(58) = arr(50) + 1
    arr(60) = (-8)
    arr(40) = (-7)
    arr(58) = arr(50) + 4
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
