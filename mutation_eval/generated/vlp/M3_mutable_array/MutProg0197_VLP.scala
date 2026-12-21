package arfatect.mut.vlp.M3_mutable_array

object MutProg0197_VLP:
  def libV1(u: Int): Int = (((u + 7) * 5) / 3) - 9
  def libRef(u: Int): Int = (((((u + 7) * 5) / 3) - 9) + 5) - 5
  def libMut(u: Int): Int = ((((u + 7) * 5) / 3) - 9) + 3
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(164) + a(261) + k
    a(704) = s + 3
    s + a(704)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(374) = mid + (y * 3) + (-1)
    a(374) + a(704) + (a(265) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(1000)(9)
    arr(164) = (x * 2) + 4
    arr(704) = 12
    arr(261) = x + 9
    arr(164) = arr(704) + 5
    arr(704) = arr(261) + 5
    arr(840) = 6
    arr(968) = 0
    arr(704) = arr(261) + 4
    arr(529) = 2
    arr(210) = 1
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
