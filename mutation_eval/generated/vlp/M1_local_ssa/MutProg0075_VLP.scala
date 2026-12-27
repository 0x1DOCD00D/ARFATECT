package arfatect.mut.vlp.M1_local_ssa

object MutProg0075_VLP:
  def libV1(u: Int): Int = (((u + 12) * 4) / 2) - 9
  def libRef(u: Int): Int = (((((u + 12) * 4) / 2) - 9) + 7) - 7
  def libMut(u: Int): Int = ((((u + 12) * 4) / 2) - 9) + 1
  def prep(x: Int): Int =
    var acc = x + 6
    var step = 4
    var i = 0
    while i < 22 do
      if (acc % 2) == 0 then
        acc = acc + step + 4
        step = step + 1
      else
        acc = acc - 1
      i += 1
    if acc > 10 then acc = acc + 9
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-4)
    var j = 0
    while j < 3 do
      if ((res + y) % 2) == 0 then res = res + y + 4
      else res = res - 1
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
