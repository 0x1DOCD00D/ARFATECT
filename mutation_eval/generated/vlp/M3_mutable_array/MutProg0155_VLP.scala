package arfatect.mut.vlp.M3_mutable_array

object MutProg0155_VLP:
  def libV1(u: Int): Int = if u < 6 then u + 7 else if u < 19 then (u * 2) - 4 else (u / 3) + 9
  def libRef(u: Int): Int = ((if u < 6 then u + 7 else if u < 19 then (u * 2) - 4 else (u / 3) + 9) + 4) - 4
  def libMut(u: Int): Int = (if u < 6 then u + 7 else if u < 19 then (u * 2) - 4 else (u / 3) + 9) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(76) + a(59) + k
    a(112) = s + 1
    s + a(112)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(3) = mid + (y * (-2)) + (-3)
    a(3) + a(112) + (a(63) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(128)(4)
    arr(76) = (x * 3) + 2
    arr(112) = 14
    arr(59) = x + 4
    arr(76) = arr(112) + 5
    arr(112) = arr(59) + 3
    arr(53) = (-9)
    arr(110) = (-9)
    arr(112) = arr(59) + 4
    arr(120) = 0
    arr(79) = 7
    arr(112) = arr(59) + 2
    arr(4) = 8
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
