package arfatect.mut.vlp.M3_mutable_array

object MutProg0172_VLP:
  def libV1(u: Int): Int = if u < (-4) then u + 8 else if u < 9 then (u * 3) - 1 else (u / 3) + 6
  def libRef(u: Int): Int = ((if u < (-4) then u + 8 else if u < 9 then (u * 3) - 1 else (u / 3) + 6) + 4) - 4
  def libMut(u: Int): Int = (if u < (-4) then u + 8 else if u < 9 then (u * 3) - 1 else (u / 3) + 6) + (-2)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(13) + a(152) + k
    a(413) = s + 7
    s + a(413)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(255) = mid + (y * 2) + 4
    a(255) + a(413) + (a(30) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(512)((-4))
    arr(13) = (x * 2) + 5
    arr(413) = 9
    arr(152) = x + 7
    arr(13) = arr(413) + 2
    arr(413) = arr(152) + 5
    arr(225) = 2
    arr(232) = 18
    arr(413) = arr(152) + 5
    arr(460) = 7
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
