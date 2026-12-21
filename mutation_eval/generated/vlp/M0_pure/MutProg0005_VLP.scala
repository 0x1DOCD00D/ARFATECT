package arfatect.mut.vlp.M0_pure

object MutProg0005_VLP:
  def libV1(u: Int): Int = (((u + 13) * 3) / 3) - (-5)
  def libRef(u: Int): Int = (((((u + 13) * 3) / 3) - (-5)) + 7) - 7
  def libMut(u: Int): Int = ((((u + 13) * 3) / 3) - (-5)) + 3
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 4) else prepRec(k - 1, acc - 1)
  def prep(x: Int): Int = { val r = prepRec(21, (x * 2) + 0); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 10 then ((mid * (-1)) + (y * (-2))) + (-4) else ((mid * 2) - (y % 2)) + 5
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
