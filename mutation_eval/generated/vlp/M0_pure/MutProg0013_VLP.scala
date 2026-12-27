package arfatect.mut.vlp.M0_pure

object MutProg0013_VLP:
  def libV1(u: Int): Int = (((u + 8) * 5) / 2) - 8
  def libRef(u: Int): Int = (((((u + 8) * 5) / 2) - 8) + 4) - 4
  def libMut(u: Int): Int = ((((u + 8) * 5) / 2) - 8) + 1
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 2) else prepRec(k - 1, acc - 3)
  def prep(x: Int): Int = { val r = prepRec(13, (x * 3) + 1); r + (r / 3) }
  def post(mid: Int, y: Int): Int = if (mid + y) > (-7) then ((mid * (-1)) + (y * (-2))) + 1 else ((mid * 2) - (y % 3)) + (-2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
