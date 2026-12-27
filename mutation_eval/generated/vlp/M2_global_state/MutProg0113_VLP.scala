package arfatect.mut.vlp.M2_global_state

object MutProg0113_VLP:
  def libV1(u: Int): Int = if u < (-2) then u + 6 else if u < 16 then (u * 2) - 9 else (u / 3) + 9
  def libRef(u: Int): Int = ((if u < (-2) then u + 6 else if u < 16 then (u * 2) - 9 else (u / 3) + 9) + 7) - 7
  def libMut(u: Int): Int = (if u < (-2) then u + 6 else if u < 16 then (u * 2) - 9 else (u / 3) + 9) + (-2)
  private var g0: Int = 11
  private var g1: Int = (-2)
  def stageA(x: Int): Int =
    g0 = (g0 + x) * 3
    if g0 > 15 then g1 = g1 + 4 else g1 = g1 - 1
    g0 + g1 + 7
  def stageB(v1: Int, k: Int): Int =
    if k <= 0 then v1 + g0 - g1
    else
      g0 = g0 + 4
      g1 = (g1 * 1) - 4
      stageB(v1 + 1, k - 1)
  def postState(mid: Int, y: Int): Int =
    g0 = g0 + mid + 6
    g1 = (g1 * 1) + y
    (mid * 2) + g0 + g1 + (y * (-1))
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    g0 = 11
    g1 = (-2)
    val v1 = stageA(x)
    val u = stageB(v1, 8)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postState(mid, y)
    (u, mid, out)
