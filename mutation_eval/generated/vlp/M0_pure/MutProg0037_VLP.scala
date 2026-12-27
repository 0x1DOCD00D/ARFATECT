package arfatect.mut.vlp.M0_pure

object MutProg0037_VLP:
  def libV1(u: Int): Int = if u < 5 then u + 10 else if u < 12 then (u * 3) - 9 else (u / 4) + 5
  def libRef(u: Int): Int = ((if u < 5 then u + 10 else if u < 12 then (u * 3) - 9 else (u / 4) + 5) + 2) - 2
  def libMut(u: Int): Int = (if u < 5 then u + 10 else if u < 12 then (u * 3) - 9 else (u / 4) + 5) + 4
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 1) else prepRec(k - 1, acc - 5)
  def prep(x: Int): Int = { val r = prepRec(14, (x * 3) + (-4)); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 16 then ((mid * (-1)) + (y * (-2))) + (-3) else ((mid * 1) - (y % 3)) + (-4)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
