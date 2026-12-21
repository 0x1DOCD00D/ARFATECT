package arfatect.mut.vlp.M0_pure

object MutProg0044_VLP:
  def libV1(u: Int): Int = ((((u * 2) + 11) % 7) * 4) + 5
  def libRef(u: Int): Int = ((((((u * 2) + 11) % 7) * 4) + 5) + 7) - 7
  def libMut(u: Int): Int = (((((u * 2) + 11) % 7) * 4) + 5) + 2
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 2) else prepRec(k - 1, acc - 2)
  def prep(x: Int): Int = { val r = prepRec(20, (x * 1) + 6); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > (-4) then ((mid * (-1)) + (y * (-2))) + 0 else ((mid * 1) - (y % 5)) + 3
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
