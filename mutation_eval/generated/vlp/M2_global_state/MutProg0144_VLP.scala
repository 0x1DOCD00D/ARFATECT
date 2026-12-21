package arfatect.mut.vlp.M2_global_state

object MutProg0144_VLP:
  def libV1(u: Int): Int = if u < 3 then u + 9 else if u < 17 then (u * 3) - 6 else (u / 4) + 4
  def libRef(u: Int): Int = ((if u < 3 then u + 9 else if u < 17 then (u * 3) - 6 else (u / 4) + 4) + 5) - 5
  def libMut(u: Int): Int = (if u < 3 then u + 9 else if u < 17 then (u * 3) - 6 else (u / 4) + 4) + 4
  private var g0: Int = 10
  private var g1: Int = (-2)
  def stageA(x: Int): Int =
    g0 = (g0 + x) * 2
    if g0 > 0 then g1 = g1 + 6 else g1 = g1 - 1
    g0 + g1 + 5
  def stageB(v1: Int, k: Int): Int =
    if k <= 0 then v1 + g0 - g1
    else
      g0 = g0 + 3
      g1 = (g1 * 1) - 4
      stageB(v1 + 1, k - 1)
  def postState(mid: Int, y: Int): Int =
    g0 = g0 + mid + 6
    g1 = (g1 * 2) + y
    (mid * 2) + g0 + g1 + (y * (-1))
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    g0 = 10
    g1 = (-2)
    val v1 = stageA(x)
    val u = stageB(v1, 5)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postState(mid, y)
    (u, mid, out)
