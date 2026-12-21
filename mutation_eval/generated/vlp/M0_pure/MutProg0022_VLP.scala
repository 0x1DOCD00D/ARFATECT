package arfatect.mut.vlp.M0_pure

object MutProg0022_VLP:
  def libV1(u: Int): Int = if u < (-2) then u + 8 else if u < 3 then (u * 2) - 2 else (u / 4) + 9
  def libRef(u: Int): Int = ((if u < (-2) then u + 8 else if u < 3 then (u * 2) - 2 else (u / 4) + 9) + 2) - 2
  def libMut(u: Int): Int = (if u < (-2) then u + 8 else if u < 3 then (u * 2) - 2 else (u / 4) + 9) + 2
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 5) else prepRec(k - 1, acc - 5)
  def prep(x: Int): Int = { val r = prepRec(16, (x * 3) + (-3)); r + (r / 3) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 15 then ((mid * (-1)) + (y * (-2))) + (-7) else ((mid * 2) - (y % 5)) + (-3)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
