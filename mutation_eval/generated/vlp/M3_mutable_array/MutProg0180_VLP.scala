package arfatect.mut.vlp.M3_mutable_array

object MutProg0180_VLP:
  def libV1(u: Int): Int = if u > 22 then (u * 3) - 12 else (u * 2) + 1
  def libRef(u: Int): Int = ((if u > 22 then (u * 3) - 12 else (u * 2) + 1) + 5) - 5
  def libMut(u: Int): Int = (if u > 22 then (u * 3) - 12 else (u * 2) + 1) + 1
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(170) + a(343) + k
    a(62) = s + 5
    s + a(62)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(81) = mid + (y * 2) + 1
    a(81) + a(62) + (a(236) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(512)(4)
    arr(170) = (x * 3) + 7
    arr(62) = 6
    arr(343) = x + 8
    arr(170) = arr(62) + 5
    arr(62) = arr(343) + 5
    arr(264) = (-7)
    arr(487) = 4
    arr(62) = arr(343) + 4
    arr(457) = 8
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
