package arfatect.mut.vlp.M0_pure

object MutProg0040_VLP:
  def libV1(u: Int): Int = if u > 11 then (u * (-2)) - 10 else (u * 3) + 1
  def libRef(u: Int): Int = ((if u > 11 then (u * (-2)) - 10 else (u * 3) + 1) + 3) - 3
  def libMut(u: Int): Int = (if u > 11 then (u * (-2)) - 10 else (u * 3) + 1) + 2
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 4) else prepRec(k - 1, acc - 4)
  def prep(x: Int): Int = { val r = prepRec(16, (x * 1) + 3); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 8 then ((mid * 2) + (y * (-2))) + 6 else ((mid * 1) - (y % 3)) + (-3)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
