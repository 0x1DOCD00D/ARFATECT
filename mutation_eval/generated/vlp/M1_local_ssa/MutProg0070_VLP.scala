package arfatect.mut.vlp.M1_local_ssa

object MutProg0070_VLP:
  def libV1(u: Int): Int = ((((u * 5) + 9) % 7) * 4) + (-5)
  def libRef(u: Int): Int = ((((((u * 5) + 9) % 7) * 4) + (-5)) + 3) - 3
  def libMut(u: Int): Int = (((((u * 5) + 9) % 7) * 4) + (-5)) + 3
  def prep(x: Int): Int =
    var acc = x + (-3)
    var step = 3
    var i = 0
    while i < 26 do
      if (acc % 3) == 0 then
        acc = acc + step + 3
        step = step + 1
      else
        acc = acc - 1
      i += 1
    if acc > 15 then acc = acc + 5
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-4)
    var j = 0
    while j < 5 do
      if ((res + y) % 3) == 0 then res = res + y + 3
      else res = res - 1
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
