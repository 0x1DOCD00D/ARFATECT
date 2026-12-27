package arfatect.mut.vlp.M1_local_ssa

object MutProg0067_VLP:
  def libV1(u: Int): Int = if u < 4 then u + 7 else if u < 19 then (u * 3) - 7 else (u / 3) + 14
  def libRef(u: Int): Int = ((if u < 4 then u + 7 else if u < 19 then (u * 3) - 7 else (u / 3) + 14) + 8) - 8
  def libMut(u: Int): Int = (if u < 4 then u + 7 else if u < 19 then (u * 3) - 7 else (u / 3) + 14) + (-2)
  def prep(x: Int): Int =
    var acc = x + (-1)
    var step = 3
    var i = 0
    while i < 27 do
      if (acc % 3) == 0 then
        acc = acc + step + 2
        step = step + 1
      else
        acc = acc - 3
      i += 1
    if acc > 4 then acc = acc + 7
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-3)
    var j = 0
    while j < 3 do
      if ((res + y) % 3) == 0 then res = res + y + 3
      else res = res - 3
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
