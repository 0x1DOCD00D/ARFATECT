package arfatect.mut.vlp.M1_local_ssa

object MutProg0082_VLP:
  def libV1(u: Int): Int = if u < (-1) then u + 3 else if u < 14 then (u * 2) - 3 else (u / 2) + 12
  def libRef(u: Int): Int = ((if u < (-1) then u + 3 else if u < 14 then (u * 2) - 3 else (u / 2) + 12) + 2) - 2
  def libMut(u: Int): Int = (if u < (-1) then u + 3 else if u < 14 then (u * 2) - 3 else (u / 2) + 12) + (-2)
  def prep(x: Int): Int =
    var acc = x + 4
    var step = 1
    var i = 0
    while i < 12 do
      if (acc % 2) == 0 then
        acc = acc + step + 5
        step = step + 1
      else
        acc = acc - 4
      i += 1
    if acc > (-4) then acc = acc + 2
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 0
    var j = 0
    while j < 2 do
      if ((res + y) % 3) == 0 then res = res + y + 3
      else res = res - 4
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
