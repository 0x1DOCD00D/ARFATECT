package arfatect.mut.vlp.M1_local_ssa

object MutProg0071_VLP:
  def libV1(u: Int): Int = (((u + 13) * 5) / 3) - 9
  def libRef(u: Int): Int = (((((u + 13) * 5) / 3) - 9) + 5) - 5
  def libMut(u: Int): Int = ((((u + 13) * 5) / 3) - 9) + 1
  def prep(x: Int): Int =
    var acc = x + 2
    var step = 4
    var i = 0
    while i < 19 do
      if (acc % 2) == 0 then
        acc = acc + step + 6
        step = step + 1
      else
        acc = acc - 2
      i += 1
    if acc > 2 then acc = acc + 9
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-3)
    var j = 0
    while j < 3 do
      if ((res + y) % 2) == 0 then res = res + y + 2
      else res = res - 1
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
