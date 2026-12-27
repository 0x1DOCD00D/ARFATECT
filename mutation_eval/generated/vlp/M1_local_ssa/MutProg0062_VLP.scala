package arfatect.mut.vlp.M1_local_ssa

object MutProg0062_VLP:
  def libV1(u: Int): Int = if u > 3 then (u * 3) - 2 else (u * 3) + 6
  def libRef(u: Int): Int = ((if u > 3 then (u * 3) - 2 else (u * 3) + 6) + 3) - 3
  def libMut(u: Int): Int = (if u > 3 then (u * 3) - 2 else (u * 3) + 6) + (-2)
  def prep(x: Int): Int =
    var acc = x + 0
    var step = 1
    var i = 0
    while i < 26 do
      if (acc % 3) == 0 then
        acc = acc + step + 3
        step = step + 1
      else
        acc = acc - 1
      i += 1
    if acc > (-3) then acc = acc + 5
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-2)
    var j = 0
    while j < 2 do
      if ((res + y) % 2) == 0 then res = res + y + 3
      else res = res - 3
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
