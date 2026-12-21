package arfatect.mut.vlp.M3_mutable_array

object MutProg0177_VLP:
  def libV1(u: Int): Int = if u < (-3) then u + 3 else if u < 2 then (u * 3) - 2 else (u / 4) + 5
  def libRef(u: Int): Int = ((if u < (-3) then u + 3 else if u < 2 then (u * 3) - 2 else (u / 4) + 5) + 5) - 5
  def libMut(u: Int): Int = (if u < (-3) then u + 3 else if u < 2 then (u * 3) - 2 else (u / 4) + 5) + (-2)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(74) + a(298) + k
    a(792) = s + 6
    s + a(792)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(40) = mid + (y * (-2)) + (-5)
    a(40) + a(792) + (a(330) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(1000)((-4))
    arr(74) = (x * 3) + 6
    arr(792) = (-4)
    arr(298) = x + 7
    arr(74) = arr(792) + 6
    arr(792) = arr(298) + 5
    arr(159) = 19
    arr(398) = 14
    arr(792) = arr(298) + 4
    arr(500) = 6
    arr(455) = (-4)
    arr(792) = arr(298) + 3
    arr(626) = 12
    arr(216) = 0
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
