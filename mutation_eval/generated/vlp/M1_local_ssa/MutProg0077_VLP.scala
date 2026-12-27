package arfatect.mut.vlp.M1_local_ssa

object MutProg0077_VLP:
  def libV1(u: Int): Int = if u < (-2) then u + 9 else if u < 6 then (u * 2) - 4 else (u / 4) + 13
  def libRef(u: Int): Int = ((if u < (-2) then u + 9 else if u < 6 then (u * 2) - 4 else (u / 4) + 13) + 8) - 8
  def libMut(u: Int): Int = (if u < (-2) then u + 9 else if u < 6 then (u * 2) - 4 else (u / 4) + 13) + 2
  def prep(x: Int): Int =
    var acc = x + 0
    var step = 3
    var i = 0
    while i < 27 do
      if (acc % 2) == 0 then
        acc = acc + step + 3
        step = step + 1
      else
        acc = acc - 4
      i += 1
    if acc > 17 then acc = acc + 9
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 5
    var j = 0
    while j < 2 do
      if ((res + y) % 2) == 0 then res = res + y + 3
      else res = res - 1
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
