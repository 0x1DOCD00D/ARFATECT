package arfatect.mut.vlp.M1_local_ssa

object MutProg0080_VLP:
  def libV1(u: Int): Int = if u < 1 then u + 10 else if u < 16 then (u * 3) - 2 else (u / 3) + 4
  def libRef(u: Int): Int = ((if u < 1 then u + 10 else if u < 16 then (u * 3) - 2 else (u / 3) + 4) + 8) - 8
  def libMut(u: Int): Int = (if u < 1 then u + 10 else if u < 16 then (u * 3) - 2 else (u / 3) + 4) + 2
  def prep(x: Int): Int =
    var acc = x + 0
    var step = 3
    var i = 0
    while i < 17 do
      if (acc % 2) == 0 then
        acc = acc + step + 1
        step = step + 1
      else
        acc = acc - 3
      i += 1
    if acc > 4 then acc = acc + 3
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 6
    var j = 0
    while j < 3 do
      if ((res + y) % 2) == 0 then res = res + y + 5
      else res = res - 2
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
