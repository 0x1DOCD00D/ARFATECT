package arfatect.mut.vlp.M1_local_ssa

object MutProg0069_VLP:
  def libV1(u: Int): Int = ((((u * 3) + 10) % 5) * 2) + 7
  def libRef(u: Int): Int = ((((((u * 3) + 10) % 5) * 2) + 7) + 8) - 8
  def libMut(u: Int): Int = (((((u * 3) + 10) % 5) * 2) + 7) + (-3)
  def prep(x: Int): Int =
    var acc = x + 7
    var step = 4
    var i = 0
    while i < 15 do
      if (acc % 2) == 0 then
        acc = acc + step + 1
        step = step + 1
      else
        acc = acc - 3
      i += 1
    if acc > (-4) then acc = acc + 2
    acc
  def post(mid: Int, y: Int): Int =
    var res = mid + 4
    var j = 0
    while j < 4 do
      if ((res + y) % 2) == 0 then res = res + y + 5
      else res = res - 1
      j += 1
    res
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
