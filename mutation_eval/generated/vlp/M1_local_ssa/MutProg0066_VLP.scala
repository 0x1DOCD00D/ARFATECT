package arfatect.mut.vlp.M1_local_ssa

object MutProg0066_VLP:
  def libV1(u: Int): Int = if u < (-3) then u + 5 else if u < 15 then (u * 3) - 5 else (u / 2) + 6
  def libRef(u: Int): Int = ((if u < (-3) then u + 5 else if u < 15 then (u * 3) - 5 else (u / 2) + 6) + 6) - 6
  def libMut(u: Int): Int = (if u < (-3) then u + 5 else if u < 15 then (u * 3) - 5 else (u / 2) + 6) + (-2)
  def prep(x: Int): Int =
    var acc = x + 4
    var step = 2
    var i = 0
    while i < 21 do
      if (acc % 3) == 0 then
        acc = acc + step + 2
        step = step + 1
      else
        acc = acc - 2
      i += 1
    if acc > (-3) then acc = acc + 6
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 2
    var j = 0
    while j < 3 do
      if ((res + y) % 2) == 0 then res = res + y + 1
      else res = res - 1
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
