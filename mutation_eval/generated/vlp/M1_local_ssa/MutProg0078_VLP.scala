package arfatect.mut.vlp.M1_local_ssa

object MutProg0078_VLP:
  def libV1(u: Int): Int = if u < 4 then u + 8 else if u < 17 then (u * 2) - 2 else (u / 2) + 5
  def libRef(u: Int): Int = ((if u < 4 then u + 8 else if u < 17 then (u * 2) - 2 else (u / 2) + 5) + 5) - 5
  def libMut(u: Int): Int = (if u < 4 then u + 8 else if u < 17 then (u * 2) - 2 else (u / 2) + 5) + 4
  def prep(x: Int): Int =
    var acc = x + 4
    var step = 4
    var i = 0
    while i < 22 do
      if (acc % 2) == 0 then
        acc = acc + step + 4
        step = step + 1
      else
        acc = acc - 4
      i += 1
    if acc > 8 then acc = acc + 5
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 4
    var j = 0
    while j < 5 do
      if ((res + y) % 2) == 0 then res = res + y + 1
      else res = res - 4
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
