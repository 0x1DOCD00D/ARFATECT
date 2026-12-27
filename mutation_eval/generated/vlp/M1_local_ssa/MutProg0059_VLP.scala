package arfatect.mut.vlp.M1_local_ssa

object MutProg0059_VLP:
  def libV1(u: Int): Int = if u < 3 then u + 10 else if u < 8 then (u * 3) - 9 else (u / 2) + 12
  def libRef(u: Int): Int = ((if u < 3 then u + 10 else if u < 8 then (u * 3) - 9 else (u / 2) + 12) + 5) - 5
  def libMut(u: Int): Int = (if u < 3 then u + 10 else if u < 8 then (u * 3) - 9 else (u / 2) + 12) + 4
  def prep(x: Int): Int =
    var acc = x + (-3)
    var step = 4
    var i = 0
    while i < 13 do
      if (acc % 2) == 0 then
        acc = acc + step + 5
        step = step + 1
      else
        acc = acc - 3
      i += 1
    if acc > 1 then acc = acc + 3
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 1
    var j = 0
    while j < 4 do
      if ((res + y) % 3) == 0 then res = res + y + 3
      else res = res - 4
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
