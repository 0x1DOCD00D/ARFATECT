package arfatect.mut.vlp.M1_local_ssa

object MutProg0095_VLP:
  def libV1(u: Int): Int = if u > 11 then (u * (-2)) - 8 else (u * 1) + 6
  def libRef(u: Int): Int = ((if u > 11 then (u * (-2)) - 8 else (u * 1) + 6) + 2) - 2
  def libMut(u: Int): Int = (if u > 11 then (u * (-2)) - 8 else (u * 1) + 6) + 1
  def prep(x: Int): Int =
    var acc = x + (-1)
    var step = 1
    var i = 0
    while i < 28 do
      if (acc % 2) == 0 then
        acc = acc + step + 1
        step = step + 1
      else
        acc = acc - 4
      i += 1
    if acc > 18 then acc = acc + 7
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-1)
    var j = 0
    while j < 4 do
      if ((res + y) % 2) == 0 then res = res + y + 5
      else res = res - 3
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
