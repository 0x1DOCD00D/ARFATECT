package arfatect.mut.vlp.M3_mutable_array

object MutProg0161_VLP:
  def libV1(u: Int): Int = if u < (-4) then u + 2 else if u < 8 then (u * 3) - 9 else (u / 2) + 14
  def libRef(u: Int): Int = ((if u < (-4) then u + 2 else if u < 8 then (u * 3) - 9 else (u / 2) + 14) + 5) - 5
  def libMut(u: Int): Int = (if u < (-4) then u + 2 else if u < 8 then (u * 3) - 9 else (u / 2) + 14) + (-2)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(987) + a(668) + k
    a(189) = s + 3
    s + a(189)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(612) = mid + (y * 3) + 4
    a(612) + a(189) + (a(573) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(1000)(0)
    arr(987) = (x * 2) + 5
    arr(189) = 5
    arr(668) = x + 7
    arr(987) = arr(189) + 5
    arr(189) = arr(668) + 5
    arr(381) = 7
    arr(460) = 5
    arr(189) = arr(668) + 2
    arr(106) = 5
    arr(811) = 15
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
