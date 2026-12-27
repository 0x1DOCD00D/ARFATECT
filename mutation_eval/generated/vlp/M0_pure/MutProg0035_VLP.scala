package arfatect.mut.vlp.M0_pure

object MutProg0035_VLP:
  def libV1(u: Int): Int = if u > 25 then (u * (-2)) - 4 else (u * 1) + 10
  def libRef(u: Int): Int = ((if u > 25 then (u * (-2)) - 4 else (u * 1) + 10) + 9) - 9
  def libMut(u: Int): Int = (if u > 25 then (u * (-2)) - 4 else (u * 1) + 10) + 1
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 1) else prepRec(k - 1, acc - 4)
  def prep(x: Int): Int = { val r = prepRec(24, (x * 2) + (-1)); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 4 then ((mid * (-1)) + (y * (-2))) + 5 else ((mid * 2) - (y % 5)) + (-5)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
