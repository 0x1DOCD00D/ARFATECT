package arfatect.mut.vlp.M0_pure

object MutProg0012_VLP:
  def libV1(u: Int): Int = if u > 18 then (u * (-2)) - 3 else (u * 2) + 6
  def libRef(u: Int): Int = ((if u > 18 then (u * (-2)) - 3 else (u * 2) + 6) + 2) - 2
  def libMut(u: Int): Int = (if u > 18 then (u * (-2)) - 3 else (u * 2) + 6) + (-2)
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 3) else prepRec(k - 1, acc - 2)
  def prep(x: Int): Int = { val r = prepRec(20, (x * 1) + 2); r + (r / 3) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 17 then ((mid * (-1)) + (y * 2)) + (-2) else ((mid * 1) - (y % 2)) + (-3)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
