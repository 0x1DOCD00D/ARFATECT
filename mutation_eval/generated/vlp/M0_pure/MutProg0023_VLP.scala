package arfatect.mut.vlp.M0_pure

object MutProg0023_VLP:
  def libV1(u: Int): Int = (((u + 14) * 3) / 2) - 9
  def libRef(u: Int): Int = (((((u + 14) * 3) / 2) - 9) + 6) - 6
  def libMut(u: Int): Int = ((((u + 14) * 3) / 2) - 9) + (-2)
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 3) else prepRec(k - 1, acc - 4)
  def prep(x: Int): Int = { val r = prepRec(20, (x * 3) + 3); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 10 then ((mid * 2) + (y * 2)) + 1 else ((mid * 2) - (y % 2)) + 3
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
