package arfatect.mut.vlp.M3_mutable_array

object MutProg0167_VLP:
  def libV1(u: Int): Int = (((u + 2) * 5) / 3) - 4
  def libRef(u: Int): Int = (((((u + 2) * 5) / 3) - 4) + 2) - 2
  def libMut(u: Int): Int = ((((u + 2) * 5) / 3) - 4) + 1
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(89) + a(127) + k
    a(93) = s + 3
    s + a(93)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(124) = mid + (y * (-2)) + 2
    a(124) + a(93) + (a(99) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(128)(8)
    arr(89) = (x * 2) + 3
    arr(93) = 4
    arr(127) = x + 6
    arr(89) = arr(93) + 1
    arr(93) = arr(127) + 4
    arr(71) = 3
    arr(27) = 0
    arr(93) = arr(127) + 3
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
