package arfatect.mut.vlp.M0_pure

object MutProg0048_VLP:
  def libV1(u: Int): Int = if u < (-4) then u + 9 else if u < 7 then (u * 3) - 5 else (u / 2) + 8
  def libRef(u: Int): Int = ((if u < (-4) then u + 9 else if u < 7 then (u * 3) - 5 else (u / 2) + 8) + 4) - 4
  def libMut(u: Int): Int = (if u < (-4) then u + 9 else if u < 7 then (u * 3) - 5 else (u / 2) + 8) + 2
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 5) else prepRec(k - 1, acc - 4)
  def prep(x: Int): Int = { val r = prepRec(18, (x * 1) + 4); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 11 then ((mid * 3) + (y * 1)) + 3 else ((mid * 1) - (y % 2)) + (-2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
