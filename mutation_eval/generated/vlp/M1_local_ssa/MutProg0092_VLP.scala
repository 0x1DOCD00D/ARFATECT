package arfatect.mut.vlp.M1_local_ssa

object MutProg0092_VLP:
  def libV1(u: Int): Int = if u > 12 then (u * (-2)) - 2 else (u * 1) + 2
  def libRef(u: Int): Int = ((if u > 12 then (u * (-2)) - 2 else (u * 1) + 2) + 7) - 7
  def libMut(u: Int): Int = (if u > 12 then (u * (-2)) - 2 else (u * 1) + 2) + 1
  def prep(x: Int): Int =
    var acc = x + 7
    var step = 5
    var i = 0
    while i < 12 do
      if (acc % 3) == 0 then
        acc = acc + step + 2
        step = step + 1
      else
        acc = acc - 5
      i += 1
    if acc > 17 then acc = acc + 8
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 4
    var j = 0
    while j < 3 do
      if ((res + y) % 3) == 0 then res = res + y + 1
      else res = res - 4
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
