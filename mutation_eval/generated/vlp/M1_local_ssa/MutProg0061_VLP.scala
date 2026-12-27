package arfatect.mut.vlp.M1_local_ssa

object MutProg0061_VLP:
  def libV1(u: Int): Int = (((u + 3) * 3) / 2) - 9
  def libRef(u: Int): Int = (((((u + 3) * 3) / 2) - 9) + 5) - 5
  def libMut(u: Int): Int = ((((u + 3) * 3) / 2) - 9) + (-2)
  def prep(x: Int): Int =
    var acc = x + 0
    var step = 3
    var i = 0
    while i < 23 do
      if (acc % 2) == 0 then
        acc = acc + step + 2
        step = step + 1
      else
        acc = acc - 5
      i += 1
    if acc > 1 then acc = acc + 8
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-3)
    var j = 0
    while j < 4 do
      if ((res + y) % 2) == 0 then res = res + y + 2
      else res = res - 3
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
