package arfatect.mut.vlp.M1_local_ssa

object MutProg0064_VLP:
  def libV1(u: Int): Int = ((((u * 2) + 5) % 5) * 4) + 3
  def libRef(u: Int): Int = ((((((u * 2) + 5) % 5) * 4) + 3) + 7) - 7
  def libMut(u: Int): Int = (((((u * 2) + 5) % 5) * 4) + 3) + 2
  def prep(x: Int): Int =
    var acc = x + 7
    var step = 5
    var i = 0
    while i < 20 do
      if (acc % 3) == 0 then
        acc = acc + step + 4
        step = step + 1
      else
        acc = acc - 4
      i += 1
    if acc > (-4) then acc = acc + 8
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + (-5)
    var j = 0
    while j < 2 do
      if ((res + y) % 2) == 0 then res = res + y + 5
      else res = res - 4
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
