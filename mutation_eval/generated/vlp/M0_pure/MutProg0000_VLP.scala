package arfatect.mut.vlp.M0_pure

object MutProg0000_VLP:
  def libV1(u: Int): Int = if u < 2 then u + 6 else if u < 15 then (u * 2) - 6 else (u / 4) + 3
  def libRef(u: Int): Int = ((if u < 2 then u + 6 else if u < 15 then (u * 2) - 6 else (u / 4) + 3) + 4) - 4
  def libMut(u: Int): Int = (if u < 2 then u + 6 else if u < 15 then (u * 2) - 6 else (u / 4) + 3) + 4
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 2) else prepRec(k - 1, acc - 4)
  def prep(x: Int): Int = { val r = prepRec(12, (x * 3) + 0); r + (r / 3) }
  def post(mid: Int, y: Int): Int = if (mid + y) > (-3) then ((mid * 2) + (y * 2)) + (-5) else ((mid * 1) - (y % 2)) + 2
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
