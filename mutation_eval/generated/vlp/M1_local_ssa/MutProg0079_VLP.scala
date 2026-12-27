package arfatect.mut.vlp.M1_local_ssa

object MutProg0079_VLP:
  def libV1(u: Int): Int = (((u + 13) * 5) / 2) - 9
  def libRef(u: Int): Int = (((((u + 13) * 5) / 2) - 9) + 4) - 4
  def libMut(u: Int): Int = ((((u + 13) * 5) / 2) - 9) + (-2)
  def prep(x: Int): Int =
    var acc = x + (-1)
    var step = 2
    var i = 0
    while i < 27 do
      if (acc % 3) == 0 then
        acc = acc + step + 6
        step = step + 1
      else
        acc = acc - 2
      i += 1
    if acc > 9 then acc = acc + 7
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 7
    var j = 0
    while j < 2 do
      if ((res + y) % 2) == 0 then res = res + y + 4
      else res = res - 1
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
