package arfatect.mut.vlp.M1_local_ssa

object MutProg0073_VLP:
  def libV1(u: Int): Int = if u < (-1) then u + 9 else if u < 9 then (u * 2) - 5 else (u / 2) + 12
  def libRef(u: Int): Int = ((if u < (-1) then u + 9 else if u < 9 then (u * 2) - 5 else (u / 2) + 12) + 8) - 8
  def libMut(u: Int): Int = (if u < (-1) then u + 9 else if u < 9 then (u * 2) - 5 else (u / 2) + 12) + 2
  def prep(x: Int): Int =
    var acc = x + 3
    var step = 4
    var i = 0
    while i < 18 do
      if (acc % 2) == 0 then
        acc = acc + step + 3
        step = step + 1
      else
        acc = acc - 5
      i += 1
    if acc > 12 then acc = acc + 5
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 7
    var j = 0
    while j < 3 do
      if ((res + y) % 3) == 0 then res = res + y + 1
      else res = res - 3
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
