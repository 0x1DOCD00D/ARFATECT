package arfatect.mut.vlp.M1_local_ssa

object MutProg0057_VLP:
  def libV1(u: Int): Int = if u < (-1) then u + 10 else if u < 11 then (u * 3) - 6 else (u / 3) + 8
  def libRef(u: Int): Int = ((if u < (-1) then u + 10 else if u < 11 then (u * 3) - 6 else (u / 3) + 8) + 8) - 8
  def libMut(u: Int): Int = (if u < (-1) then u + 10 else if u < 11 then (u * 3) - 6 else (u / 3) + 8) + 2
  def prep(x: Int): Int =
    var acc = x + 6
    var step = 2
    var i = 0
    while i < 26 do
      if (acc % 3) == 0 then
        acc = acc + step + 1
        step = step + 1
      else
        acc = acc - 2
      i += 1
    if acc > 12 then acc = acc + 5
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-2)
    var j = 0
    while j < 4 do
      if ((res + y) % 2) == 0 then res = res + y + 4
      else res = res - 3
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
