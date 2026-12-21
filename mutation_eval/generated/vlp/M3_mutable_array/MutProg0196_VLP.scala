package arfatect.mut.vlp.M3_mutable_array

object MutProg0196_VLP:
  def libV1(u: Int): Int = if u > (-5) then (u * (-2)) - 2 else (u * 2) + 9
  def libRef(u: Int): Int = ((if u > (-5) then (u * (-2)) - 2 else (u * 2) + 9) + 5) - 5
  def libMut(u: Int): Int = (if u > (-5) then (u * (-2)) - 2 else (u * 2) + 9) + (-2)
  def mutateArr(a: Array[Int], k: Int): Int =
    val s = a(109) + a(198) + k
    a(389) = s + 2
    s + a(389)
  def postArr(a: Array[Int], mid: Int, y: Int): Int =
    a(317) = mid + (y * (-2)) + 0
    a(317) + a(389) + (a(60) * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val arr = Array.fill(512)(6)
    arr(109) = (x * 2) + 2
    arr(389) = 2
    arr(198) = x + 11
    arr(109) = arr(389) + 1
    arr(389) = arr(198) + 2
    arr(415) = 0
    arr(472) = 11
    arr(389) = arr(198) + 3
    val u = mutateArr(arr, x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postArr(arr, mid, y)
    (u, mid, out)
