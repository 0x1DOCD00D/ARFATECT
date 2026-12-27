package arfatect.mut.vlp.M3_mutable_array

object MutProg0152_VLP:
  def libV1(u: Int): Int = if u < 4 then u + 3 else if u < 15 then (u * 2) - 6 else (u / 3) + 13
  def libRef(u: Int): Int = ((if u < 4 then u + 3 else if u < 15 then (u * 2) - 6 else (u / 3) + 13) + 9) - 9
  def libMut(u: Int): Int = (if u < 4 then u + 3 else if u < 15 then (u * 2) - 6 else (u / 3) + 13) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(172) + a(424) + k
    a(341) = s + 6
    s + a(341)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(247) = mid + (y * 3) + (-4)
    a(247) + a(341) + (a(432) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(512)((-2))
    arr(172) = (x * 3) + 4
    arr(341) = 13
    arr(424) = x + 5
    arr(172) = arr(341) + 6
    arr(341) = arr(424) + 2
    arr(476) = (-4)
    arr(212) = 13
    arr(341) = arr(424) + 3
    arr(497) = 18
    arr(21) = (-9)
    arr(341) = arr(424) + 3
    arr(501) = 13
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
