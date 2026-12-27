package arfatect.mut.vlp.M1_local_ssa

object MutProg0055_VLP:
  def libV1(u: Int): Int = if u < (-2) then u + 8 else if u < 9 then (u * 2) - 7 else (u / 4) + 12
  def libRef(u: Int): Int = ((if u < (-2) then u + 8 else if u < 9 then (u * 2) - 7 else (u / 4) + 12) + 6) - 6
  def libMut(u: Int): Int = (if u < (-2) then u + 8 else if u < 9 then (u * 2) - 7 else (u / 4) + 12) + (-2)
  def prep(x: Int): Int =
    var acc = x + 2
    var step = 1
    var i = 0
    while i < 16 do
      if (acc % 3) == 0 then
        acc = acc + step + 3
        step = step + 1
      else
        acc = acc - 1
      i += 1
    if acc > 4 then acc = acc + 9
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 3
    var j = 0
    while j < 3 do
      if ((res + y) % 3) == 0 then res = res + y + 2
      else res = res - 2
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
