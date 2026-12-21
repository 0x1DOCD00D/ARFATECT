package arfatect.mut.vlp.M1_local_ssa

object MutProg0098_VLP:
  def libV1(u: Int): Int = if u < (-2) then u + 10 else if u < 3 then (u * 2) - 1 else (u / 3) + 7
  def libRef(u: Int): Int = ((if u < (-2) then u + 10 else if u < 3 then (u * 2) - 1 else (u / 3) + 7) + 4) - 4
  def libMut(u: Int): Int = (if u < (-2) then u + 10 else if u < 3 then (u * 2) - 1 else (u / 3) + 7) + (-2)
  def prep(x: Int): Int =
    var acc = x + 1
    var step = 1
    var i = 0
    while i < 13 do
      if (acc % 3) == 0 then
        acc = acc + step + 2
        step = step + 1
      else
        acc = acc - 2
      i += 1
    if acc > 4 then acc = acc + 6
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 5
    var j = 0
    while j < 4 do
      if ((res + y) % 3) == 0 then res = res + y + 1
      else res = res - 1
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
