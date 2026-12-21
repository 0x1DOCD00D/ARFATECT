package arfatect.mut.vlp.M0_pure

object MutProg0010_VLP:
  def libV1(u: Int): Int = if u < (-3) then u + 7 else if u < 7 then (u * 3) - 3 else (u / 4) + 8
  def libRef(u: Int): Int = ((if u < (-3) then u + 7 else if u < 7 then (u * 3) - 3 else (u / 4) + 8) + 9) - 9
  def libMut(u: Int): Int = (if u < (-3) then u + 7 else if u < 7 then (u * 3) - 3 else (u / 4) + 8) + 2
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 5) else prepRec(k - 1, acc - 2)
  def prep(x: Int): Int = { val r = prepRec(19, (x * 2) + (-2)); r + (r / 2) }
  def post(mid: Int, y: Int): Int = if (mid + y) > 8 then ((mid * 2) + (y * (-2))) + 9 else ((mid * 2) - (y % 2)) + 8
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
