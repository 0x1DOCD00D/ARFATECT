package arfatect.mut.vlp.M3_mutable_array

object MutProg0193_VLP:
  def libV1(u: Int): Int = if u > 25 then (u * (-2)) - 5 else (u * 1) + 6
  def libRef(u: Int): Int = ((if u > 25 then (u * (-2)) - 5 else (u * 1) + 6) + 2) - 2
  def libMut(u: Int): Int = (if u > 25 then (u * (-2)) - 5 else (u * 1) + 6) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(247) + a(535) + k
    a(989) = s + 3
    s + a(989)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(282) = mid + (y * (-2)) + (-1)
    a(282) + a(989) + (a(246) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(1000)(2)
    arr(247) = (x * 2) + 6
    arr(989) = 1
    arr(535) = x + 3
    arr(247) = arr(989) + 6
    arr(989) = arr(535) + 4
    arr(127) = (-4)
    arr(909) = 13
    arr(989) = arr(535) + 1
    arr(506) = 15
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
