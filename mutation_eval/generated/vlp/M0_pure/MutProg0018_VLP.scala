package arfatect.mut.vlp.M0_pure

object MutProg0018_VLP:
  def libV1(u: Int): Int = if u < (-3) then u + 10 else if u < 2 then (u * 2) - 9 else (u / 4) + 8
  def libRef(u: Int): Int = ((if u < (-3) then u + 10 else if u < 2 then (u * 2) - 9 else (u / 4) + 8) + 6) - 6
  def libMut(u: Int): Int = (if u < (-3) then u + 10 else if u < 2 then (u * 2) - 9 else (u / 4) + 8) + 4
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 3) else prepRec(k - 1, acc - 2)
  def prep(x: Int): Int = { val r = prepRec(14, (x * 2) + 8); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 8 then ((mid * 2) + (y * 2)) + 7 else ((mid * 2) - (y % 2)) + (-4)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
