package arfatect.mut.vlp.M1_local_ssa

object MutProg0099_VLP:
  def libV1(u: Int): Int = ((((u * 2) + 5) % 9) * 4) + 0
  def libRef(u: Int): Int = ((((((u * 2) + 5) % 9) * 4) + 0) + 2) - 2
  def libMut(u: Int): Int = (((((u * 2) + 5) % 9) * 4) + 0) + 2
  def prep(x: Int): Int =
    var acc = x + (-3)
    var step = 2
    var i = 0
    while i < 24 do
      if (acc % 3) == 0 then
        acc = acc + step + 4
        step = step + 1
      else
        acc = acc - 1
      i += 1
    if acc > 3 then acc = acc + 4
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 6
    var j = 0
    while j < 4 do
      if ((res + y) % 2) == 0 then res = res + y + 3
      else res = res - 2
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
