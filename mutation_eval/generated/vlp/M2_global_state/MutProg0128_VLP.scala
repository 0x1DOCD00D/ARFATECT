package arfatect.mut.vlp.M2_global_state

object MutProg0128_VLP:
  def libV1(u: Int): Int = (((u + 5) * 5) / 2) - 7
  def libRef(u: Int): Int = (((((u + 5) * 5) / 2) - 7) + 4) - 4
  def libMut(u: Int): Int = ((((u + 5) * 5) / 2) - 7) + (-2)
  private var g0: Int = 0
  private var g1: Int = 1
  def stageA(x: Int): Int =
    g0 = (g0 + x) * 3
    if g0 > 3 then g1 = g1 + 7 else g1 = g1 - 1
    g0 + g1 + 6
  def stageB(v1: Int, k: Int): Int =
    if k <= 0 then v1 + g0 - g1
    else
      g0 = g0 + 1
      g1 = (g1 * 2) - 5
      stageB(v1 + 1, k - 1)
  def postState(mid: Int, y: Int): Int =
    g0 = g0 + mid + 3
    g1 = (g1 * 1) + y
    (mid * 2) + g0 + g1 + (y * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    g0 = 0
    g1 = 1
    val v1 = stageA(x)
    val u = stageB(v1, 9)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postState(mid, y)
    (u, mid, out)
