package arfatect.mut.vlp.M0_pure

object MutProg0030_VLP:
  def libV1(u: Int): Int = ((((u * 2) + 5) % 11) * 4) + 6
  def libRef(u: Int): Int = ((((((u * 2) + 5) % 11) * 4) + 6) + 2) - 2
  def libMut(u: Int): Int = (((((u * 2) + 5) % 11) * 4) + 6) + 2
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 3) else prepRec(k - 1, acc - 1)
  def prep(x: Int): Int = { val r = prepRec(18, (x * 2) + 3); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > (-1) then ((mid * 2) + (y * 2)) + (-5) else ((mid * 1) - (y % 2)) + 1
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
