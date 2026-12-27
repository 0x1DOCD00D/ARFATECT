package arfatect.mut.vlp.M1_local_ssa

object MutProg0091_VLP:
  def libV1(u: Int): Int = if u > 2 then (u * 3) - 4 else (u * 3) + 8
  def libRef(u: Int): Int = ((if u > 2 then (u * 3) - 4 else (u * 3) + 8) + 6) - 6
  def libMut(u: Int): Int = (if u > 2 then (u * 3) - 4 else (u * 3) + 8) + 3
  def prep(x: Int): Int =
    var acc = x + (-1)
    var step = 5
    var i = 0
    while i < 20 do
      if (acc % 2) == 0 then
        acc = acc + step + 2
        step = step + 1
      else
        acc = acc - 1
      i += 1
    if acc > 11 then acc = acc + 6
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-5)
    var j = 0
    while j < 4 do
      if ((res + y) % 2) == 0 then res = res + y + 1
      else res = res - 3
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
