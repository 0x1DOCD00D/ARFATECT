package arfatect.mut.vlp.M0_pure

object MutProg0006_VLP:
  def libV1(u: Int): Int = ((((u * 2) + 9) % 9) * 4) + (-5)
  def libRef(u: Int): Int = ((((((u * 2) + 9) % 9) * 4) + (-5)) + 5) - 5
  def libMut(u: Int): Int = (((((u * 2) + 9) % 9) * 4) + (-5)) + (-3)
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 1) else prepRec(k - 1, acc - 5)
  def prep(x: Int): Int = { val r = prepRec(14, (x * 1) + 0); r + (r / 3) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 19 then ((mid * 2) + (y * 1)) + (-1) else ((mid * 1) - (y % 2)) + 5
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
