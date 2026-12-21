package arfatect.mut.vlp.M0_pure

object MutProg0028_VLP:
  def libV1(u: Int): Int = if u > 24 then (u * (-2)) - 10 else (u * 3) + 9
  def libRef(u: Int): Int = ((if u > 24 then (u * (-2)) - 10 else (u * 3) + 9) + 7) - 7
  def libMut(u: Int): Int = (if u > 24 then (u * (-2)) - 10 else (u * 3) + 9) + 2
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 4) else prepRec(k - 1, acc - 4)
  def prep(x: Int): Int = { val r = prepRec(28, (x * 3) + 1); r + (r / 3) }
  def post(mid: Int, y: Int): Int = if (mid + y) > (-6) then ((mid * (-1)) + (y * 2)) + 3 else ((mid * 2) - (y % 2)) + (-3)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
