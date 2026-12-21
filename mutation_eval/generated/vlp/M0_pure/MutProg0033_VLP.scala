package arfatect.mut.vlp.M0_pure

object MutProg0033_VLP:
  def libV1(u: Int): Int = (((u + 8) * 5) / 3) - (-5)
  def libRef(u: Int): Int = (((((u + 8) * 5) / 3) - (-5)) + 6) - 6
  def libMut(u: Int): Int = ((((u + 8) * 5) / 3) - (-5)) + 1
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 5) else prepRec(k - 1, acc - 4)
  def prep(x: Int): Int = { val r = prepRec(22, (x * 2) + (-1)); r + (r / 3) }
  def post(mid: Int, y: Int): Int = if (mid + y) > (-1) then ((mid * (-1)) + (y * 1)) + 9 else ((mid * 2) - (y % 2)) + 9
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
