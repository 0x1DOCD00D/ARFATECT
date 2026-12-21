package arfatect.mut.vlp.M1_local_ssa

object MutProg0050_VLP:
  def libV1(u: Int): Int = ((((u * 3) + 4) % 7) * 3) + 3
  def libRef(u: Int): Int = ((((((u * 3) + 4) % 7) * 3) + 3) + 8) - 8
  def libMut(u: Int): Int = (((((u * 3) + 4) % 7) * 3) + 3) + 2
  def prep(x: Int): Int =
    var acc = x + 6
    var step = 3
    var i = 0
    while i < 24 do
      if (acc % 3) == 0 then
        acc = acc + step + 2
        step = step + 1
      else
        acc = acc - 5
      i += 1
    if acc > 2 then acc = acc + 5
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 8
    var j = 0
    while j < 2 do
      if ((res + y) % 3) == 0 then res = res + y + 5
      else res = res - 4
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
