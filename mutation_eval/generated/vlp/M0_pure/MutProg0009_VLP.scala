package arfatect.mut.vlp.M0_pure

object MutProg0009_VLP:
  def libV1(u: Int): Int = (((u + 3) * 5) / 2) - 7
  def libRef(u: Int): Int = (((((u + 3) * 5) / 2) - 7) + 3) - 3
  def libMut(u: Int): Int = ((((u + 3) * 5) / 2) - 7) + (-2)
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 6) else prepRec(k - 1, acc - 4)
  def prep(x: Int): Int = { val r = prepRec(19, (x * 3) + 8); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 12 then ((mid * 3) + (y * 1)) + 8 else ((mid * 2) - (y % 2)) + 2
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
