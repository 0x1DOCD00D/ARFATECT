package arfatect.mut.vlp.M0_pure

object MutProg0027_VLP:
  def libV1(u: Int): Int = if u < (-1) then u + 10 else if u < 16 then (u * 3) - 5 else (u / 4) + 14
  def libRef(u: Int): Int = ((if u < (-1) then u + 10 else if u < 16 then (u * 3) - 5 else (u / 4) + 14) + 6) - 6
  def libMut(u: Int): Int = (if u < (-1) then u + 10 else if u < 16 then (u * 3) - 5 else (u / 4) + 14) + (-2)
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 5) else prepRec(k - 1, acc - 4)
  def prep(x: Int): Int = { val r = prepRec(22, (x * 1) + 4); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 9 then ((mid * 3) + (y * (-2))) + (-7) else ((mid * 2) - (y % 3)) + 1
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
