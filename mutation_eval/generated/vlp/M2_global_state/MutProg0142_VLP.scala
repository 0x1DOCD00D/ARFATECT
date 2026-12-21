package arfatect.mut.vlp.M2_global_state

object MutProg0142_VLP:
  def libV1(u: Int): Int = (((u + 10) * 3) / 3) - 8
  def libRef(u: Int): Int = (((((u + 10) * 3) / 3) - 8) + 4) - 4
  def libMut(u: Int): Int = ((((u + 10) * 3) / 3) - 8) + 1
  private var g0: Int = 2
  private var g1: Int = 4
  def stageA(x: Int): Int =
    g0 = (g0 + x) * 2
    if g0 > 3 then g1 = g1 + 9 else g1 = g1 - 1
    g0 + g1 + 1
  def stageB(v1: Int, k: Int): Int =
    if k <= 0 then v1 + g0 - g1
    else
      g0 = g0 + 3
      g1 = (g1 * 2) - 1
      stageB(v1 + 1, k - 1)
  def postState(mid: Int, y: Int): Int =
    g0 = g0 + mid + 2
    g1 = (g1 * 2) + y
    (mid * 2) + g0 + g1 + (y * (-1))
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    g0 = 2
    g1 = 4
    val v1 = stageA(x)
    val u = stageB(v1, 6)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postState(mid, y)
    (u, mid, out)
