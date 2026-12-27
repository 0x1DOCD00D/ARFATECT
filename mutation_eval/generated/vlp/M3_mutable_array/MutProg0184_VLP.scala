package arfatect.mut.vlp.M3_mutable_array

object MutProg0184_VLP:
  def libV1(u: Int): Int = if u > (-5) then (u * (-2)) - 7 else (u * 2) + 8
  def libRef(u: Int): Int = ((if u > (-5) then (u * (-2)) - 7 else (u * 2) + 8) + 2) - 2
  def libMut(u: Int): Int = (if u > (-5) then (u * (-2)) - 7 else (u * 2) + 8) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(151) + a(297) + k
    a(111) = s + 5
    s + a(111)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(84) = mid + (y * 3) + (-3)
    a(84) + a(111) + (a(135) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(512)((-3))
    arr(151) = (x * 3) + 4
    arr(111) = 15
    arr(297) = x + 2
    arr(151) = arr(111) + 6
    arr(111) = arr(297) + 3
    arr(41) = 9
    arr(211) = 17
    arr(111) = arr(297) + 1
    arr(444) = (-2)
    arr(416) = 0
    arr(111) = arr(297) + 2
    arr(423) = (-8)
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
