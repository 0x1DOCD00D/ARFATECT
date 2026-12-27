package arfatect.mut.vlp.M3_mutable_array

object MutProg0181_VLP:
  def libV1(u: Int): Int = (((u + 9) * 5) / 3) - (-4)
  def libRef(u: Int): Int = (((((u + 9) * 5) / 3) - (-4)) + 8) - 8
  def libMut(u: Int): Int = ((((u + 9) * 5) / 3) - (-4)) + 3
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(944) + a(718) + k
    a(723) = s + 8
    s + a(723)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(15) = mid + (y * (-2)) + (-1)
    a(15) + a(723) + (a(820) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(1000)(7)
    arr(944) = (x * 3) + 5
    arr(723) = (-6)
    arr(718) = x + 3
    arr(944) = arr(723) + 4
    arr(723) = arr(718) + 5
    arr(183) = 7
    arr(536) = 10
    arr(723) = arr(718) + 5
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
