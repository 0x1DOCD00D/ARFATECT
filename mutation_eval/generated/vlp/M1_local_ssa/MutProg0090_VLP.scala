package arfatect.mut.vlp.M1_local_ssa

object MutProg0090_VLP:
  def libV1(u: Int): Int = if u < 2 then u + 7 else if u < 13 then (u * 3) - 9 else (u / 3) + 4
  def libRef(u: Int): Int = ((if u < 2 then u + 7 else if u < 13 then (u * 3) - 9 else (u / 3) + 4) + 5) - 5
  def libMut(u: Int): Int = (if u < 2 then u + 7 else if u < 13 then (u * 3) - 9 else (u / 3) + 4) + 4
  def prep(x: Int): Int =
    var acc = x + 3
    var step = 4
    var i = 0
    while i < 13 do
      if (acc % 3) == 0 then
        acc = acc + step + 5
        step = step + 1
      else
        acc = acc - 4
      i += 1
    if acc > 5 then acc = acc + 7
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-3)
    var j = 0
    while j < 3 do
      if ((res + y) % 2) == 0 then res = res + y + 5
      else res = res - 1
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
