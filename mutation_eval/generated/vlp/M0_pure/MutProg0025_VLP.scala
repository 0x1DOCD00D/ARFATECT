package arfatect.mut.vlp.M0_pure

object MutProg0025_VLP:
  def libV1(u: Int): Int = if u < 6 then u + 10 else if u < 19 then (u * 3) - 1 else (u / 3) + 5
  def libRef(u: Int): Int = ((if u < 6 then u + 10 else if u < 19 then (u * 3) - 1 else (u / 3) + 5) + 7) - 7
  def libMut(u: Int): Int = (if u < 6 then u + 10 else if u < 19 then (u * 3) - 1 else (u / 3) + 5) + (-2)
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 2) else prepRec(k - 1, acc - 4)
  def prep(x: Int): Int = { val r = prepRec(18, (x * 1) + 2); r + (r / 3) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 0 then ((mid * 3) + (y * 2)) + 8 else ((mid * 1) - (y % 3)) + (-4)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
