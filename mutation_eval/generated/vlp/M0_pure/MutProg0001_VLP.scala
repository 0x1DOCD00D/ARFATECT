package arfatect.mut.vlp.M0_pure

object MutProg0001_VLP:
  def libV1(u: Int): Int = if u < 3 then u + 5 else if u < 9 then (u * 2) - 3 else (u / 3) + 3
  def libRef(u: Int): Int = ((if u < 3 then u + 5 else if u < 9 then (u * 2) - 3 else (u / 3) + 3) + 6) - 6
  def libMut(u: Int): Int = (if u < 3 then u + 5 else if u < 9 then (u * 2) - 3 else (u / 3) + 3) + (-2)
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 1) else prepRec(k - 1, acc - 5)
  def prep(x: Int): Int = { val r = prepRec(18, (x * 2) + (-2)); r + (r / 3) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 13 then ((mid * 2) + (y * 2)) + (-4) else ((mid * 1) - (y % 3)) + (-2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
