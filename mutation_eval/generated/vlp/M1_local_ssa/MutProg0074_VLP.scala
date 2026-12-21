package arfatect.mut.vlp.M1_local_ssa

object MutProg0074_VLP:
  def libV1(u: Int): Int = ((((u * 5) + 9) % 7) * 4) + 10
  def libRef(u: Int): Int = ((((((u * 5) + 9) % 7) * 4) + 10) + 6) - 6
  def libMut(u: Int): Int = (((((u * 5) + 9) % 7) * 4) + 10) + (-3)
  def prep(x: Int): Int =
    var acc = x + 1
    var step = 1
    var i = 0
    while i < 21 do
      if (acc % 2) == 0 then
        acc = acc + step + 6
        step = step + 1
      else
        acc = acc - 1
      i += 1
    if acc > 11 then acc = acc + 9
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-2)
    var j = 0
    while j < 4 do
      if ((res + y) % 2) == 0 then res = res + y + 2
      else res = res - 2
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
