package arfatect.mut.vlp.M3_mutable_array

object MutProg0164_VLP:
  def libV1(u: Int): Int = if u < 2 then u + 2 else if u < 10 then (u * 2) - 4 else (u / 4) + 9
  def libRef(u: Int): Int = ((if u < 2 then u + 2 else if u < 10 then (u * 2) - 4 else (u / 4) + 9) + 2) - 2
  def libMut(u: Int): Int = (if u < 2 then u + 2 else if u < 10 then (u * 2) - 4 else (u / 4) + 9) + 2
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(32) + a(398) + k
    a(312) = s + 2
    s + a(312)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(155) = mid + (y * 3) + 4
    a(155) + a(312) + (a(43) * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(512)((-1))
    arr(32) = (x * 2) + 7
    arr(312) = (-2)
    arr(398) = x + 3
    arr(32) = arr(312) + 3
    arr(312) = arr(398) + 2
    arr(111) = 3
    arr(308) = 12
    arr(312) = arr(398) + 1
    arr(36) = 0
    arr(421) = 4
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
