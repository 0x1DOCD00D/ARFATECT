package arfatect.mut.vlp.M1_local_ssa

object MutProg0086_VLP:
  def libV1(u: Int): Int = ((((u * 2) + 9) % 11) * 4) + 4
  def libRef(u: Int): Int = ((((((u * 2) + 9) % 11) * 4) + 4) + 8) - 8
  def libMut(u: Int): Int = (((((u * 2) + 9) % 11) * 4) + 4) + 3
  def prep(x: Int): Int =
    var acc = x + 7
    var step = 4
    var i = 0
    while i < 14 do
      if (acc % 3) == 0 then
        acc = acc + step + 5
        step = step + 1
      else
        acc = acc - 1
      i += 1
    if acc > 3 then acc = acc + 3
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-1)
    var j = 0
    while j < 2 do
      if ((res + y) % 2) == 0 then res = res + y + 2
      else res = res - 1
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
