package arfatect.mut.vlp.M0_pure

object MutProg0043_VLP:
  def libV1(u: Int): Int = if u > 5 then (u * (-2)) - 8 else (u * 2) + 9
  def libRef(u: Int): Int = ((if u > 5 then (u * (-2)) - 8 else (u * 2) + 9) + 4) - 4
  def libMut(u: Int): Int = (if u > 5 then (u * (-2)) - 8 else (u * 2) + 9) + 2
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 6) else prepRec(k - 1, acc - 1)
  def prep(x: Int): Int = { val r = prepRec(21, (x * 2) + 0); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 8 then ((mid * 2) + (y * (-2))) + 4 else ((mid * 2) - (y % 5)) + 4
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
