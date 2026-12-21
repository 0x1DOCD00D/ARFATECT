package arfatect.mut.vlp.M3_mutable_array

object MutProg0174_VLP:
  def libV1(u: Int): Int = if u < (-2) then u + 2 else if u < 6 then (u * 3) - 8 else (u / 4) + 11
  def libRef(u: Int): Int = ((if u < (-2) then u + 2 else if u < 6 then (u * 3) - 8 else (u / 4) + 11) + 6) - 6
  def libMut(u: Int): Int = (if u < (-2) then u + 2 else if u < 6 then (u * 3) - 8 else (u / 4) + 11) + (-2)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(1) + a(29) + k
    a(4) = s + 8
    s + a(4)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(31) = mid + (y * (-2)) + 8
    a(31) + a(4) + (a(19) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(32)(6)
    arr(1) = (x * 3) + 7
    arr(4) = 15
    arr(29) = x + 6
    arr(1) = arr(4) + 5
    arr(4) = arr(29) + 4
    arr(5) = (-6)
    arr(27) = 16
    arr(4) = arr(29) + 4
    arr(15) = 3
    arr(20) = (-6)
    arr(4) = arr(29) + 3
    arr(0) = (-8)
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
