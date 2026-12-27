package arfatect.mut.vlp.M0_pure

object MutProg0021_VLP:
  def libV1(u: Int): Int = ((((u * 5) + 3) % 11) * 2) + 8
  def libRef(u: Int): Int = ((((((u * 5) + 3) % 11) * 2) + 8) + 8) - 8
  def libMut(u: Int): Int = (((((u * 5) + 3) % 11) * 2) + 8) + 2
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 1) else prepRec(k - 1, acc - 1)
  def prep(x: Int): Int = { val r = prepRec(22, (x * 1) + 4); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > (-9) then ((mid * 2) + (y * 2)) + (-5) else ((mid * 1) - (y % 2)) + 4
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
