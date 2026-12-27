package arfatect.mut.vlp.M1_local_ssa

object MutProg0089_VLP:
  def libV1(u: Int): Int = if u > 17 then (u * 2) - 3 else (u * 2) + 6
  def libRef(u: Int): Int = ((if u > 17 then (u * 2) - 3 else (u * 2) + 6) + 5) - 5
  def libMut(u: Int): Int = (if u > 17 then (u * 2) - 3 else (u * 2) + 6) + 1
  def prep(x: Int): Int =
    var acc = x + (-2)
    var step = 3
    var i = 0
    while i < 25 do
      if (acc % 2) == 0 then
        acc = acc + step + 3
        step = step + 1
      else
        acc = acc - 1
      i += 1
    if acc > 4 then acc = acc + 4
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-3)
    var j = 0
    while j < 3 do
      if ((res + y) % 2) == 0 then res = res + y + 1
      else res = res - 2
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
