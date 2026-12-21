package arfatect.mut.vlp.M3_mutable_array

object MutProg0192_VLP:
  def libV1(u: Int): Int = if u < (-2) then u + 6 else if u < 16 then (u * 3) - 8 else (u / 4) + 9
  def libRef(u: Int): Int = ((if u < (-2) then u + 6 else if u < 16 then (u * 3) - 8 else (u / 4) + 9) + 4) - 4
  def libMut(u: Int): Int = (if u < (-2) then u + 6 else if u < 16 then (u * 3) - 8 else (u / 4) + 9) + 4
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(386) + a(87) + k
    a(88) = s + 4
    s + a(88)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(92) = mid + (y * 3) + 4
    a(92) + a(88) + (a(399) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(512)((-2))
    arr(386) = (x * 2) + 5
    arr(88) = (-3)
    arr(87) = x + 7
    arr(386) = arr(88) + 2
    arr(88) = arr(87) + 2
    arr(251) = 13
    arr(28) = 1
    arr(88) = arr(87) + 4
    arr(213) = 7
    arr(335) = 8
    arr(88) = arr(87) + 2
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
