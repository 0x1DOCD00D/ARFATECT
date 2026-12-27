package arfatect.mut.vlp.M0_pure

object MutProg0016_VLP:
  def libV1(u: Int): Int = if u > 16 then (u * 2) - 15 else (u * 2) + 8
  def libRef(u: Int): Int = ((if u > 16 then (u * 2) - 15 else (u * 2) + 8) + 8) - 8
  def libMut(u: Int): Int = (if u > 16 then (u * 2) - 15 else (u * 2) + 8) + (-2)
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 5) else prepRec(k - 1, acc - 4)
  def prep(x: Int): Int = { val r = prepRec(28, (x * 1) + 3); r + (r / 3) }
  def post(mid: Int, y: Int): Int = if (mid + y) > (-4) then ((mid * 3) + (y * (-2))) + (-5) else ((mid * 1) - (y % 5)) + 5
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
