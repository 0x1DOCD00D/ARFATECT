package arfatect.mut.vlp.M1_local_ssa

object MutProg0087_VLP:
  def libV1(u: Int): Int = if u > 4 then (u * (-2)) - 7 else (u * 1) + 11
  def libRef(u: Int): Int = ((if u > 4 then (u * (-2)) - 7 else (u * 1) + 11) + 6) - 6
  def libMut(u: Int): Int = (if u > 4 then (u * (-2)) - 7 else (u * 1) + 11) + 3
  def prep(x: Int): Int =
    var acc = x + 0
    var step = 2
    var i = 0
    while i < 17 do
      if (acc % 2) == 0 then
        acc = acc + step + 4
        step = step + 1
      else
        acc = acc - 3
      i += 1
    if acc > 17 then acc = acc + 7
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 2
    var j = 0
    while j < 4 do
      if ((res + y) % 3) == 0 then res = res + y + 1
      else res = res - 3
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
