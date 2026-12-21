package arfatect.mut.vlp.M0_pure

object MutProg0029_VLP:
  def libV1(u: Int): Int = if u < 5 then u + 6 else if u < 10 then (u * 3) - 9 else (u / 2) + 3
  def libRef(u: Int): Int = ((if u < 5 then u + 6 else if u < 10 then (u * 3) - 9 else (u / 2) + 3) + 3) - 3
  def libMut(u: Int): Int = (if u < 5 then u + 6 else if u < 10 then (u * 3) - 9 else (u / 2) + 3) + 2
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 2) == 0 then prepRec(k - 1, (acc + k) + 3) else prepRec(k - 1, acc - 2)
  def prep(x: Int): Int = { val r = prepRec(12, (x * 3) + 1); r + (r / 3) }
  def post(mid: Int, y: Int): Int = if (mid + y) > (-3) then ((mid * 3) + (y * 2)) + (-4) else ((mid * 1) - (y % 2)) + 4
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
