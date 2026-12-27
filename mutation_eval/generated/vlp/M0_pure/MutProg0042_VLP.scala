package arfatect.mut.vlp.M0_pure

object MutProg0042_VLP:
  def libV1(u: Int): Int = (((u + 5) * 4) / 2) - (-1)
  def libRef(u: Int): Int = (((((u + 5) * 4) / 2) - (-1)) + 2) - 2
  def libMut(u: Int): Int = ((((u + 5) * 4) / 2) - (-1)) + 1
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 4) else prepRec(k - 1, acc - 1)
  def prep(x: Int): Int = { val r = prepRec(18, (x * 3) + 3); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 14 then ((mid * 2) + (y * (-2))) + 7 else ((mid * 2) - (y % 3)) + 1
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
