package arfatect.mut.vlp.M1_local_ssa

object MutProg0097_VLP:
  def libV1(u: Int): Int = ((((u * 3) + 11) % 9) * 2) + 1
  def libRef(u: Int): Int = ((((((u * 3) + 11) % 9) * 2) + 1) + 7) - 7
  def libMut(u: Int): Int = (((((u * 3) + 11) % 9) * 2) + 1) + (-3)
  def prep(x: Int): Int =
    var acc = x + (-1)
    var step = 2
    var i = 0
    while i < 15 do
      if (acc % 3) == 0 then
        acc = acc + step + 1
        step = step + 1
      else
        acc = acc - 4
      i += 1
    if acc > 12 then acc = acc + 4
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-1)
    var j = 0
    while j < 3 do
      if ((res + y) % 2) == 0 then res = res + y + 3
      else res = res - 4
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
