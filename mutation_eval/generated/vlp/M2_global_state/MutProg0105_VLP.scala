package arfatect.mut.vlp.M2_global_state

object MutProg0105_VLP:
  def libV1(u: Int): Int = ((((u * 2) + 3) % 7) * 2) + (-1)
  def libRef(u: Int): Int = ((((((u * 2) + 3) % 7) * 2) + (-1)) + 2) - 2
  def libMut(u: Int): Int = (((((u * 2) + 3) % 7) * 2) + (-1)) + (-3)
  private var g0: Int = 12
  private var g1: Int = (-1)
  def stageA(x: Int): Int =
    g0 = (g0 + x) * 3
    if g0 > 4 then g1 = g1 + 4 else g1 = g1 - 1
    g0 + g1 + 5
  def stageB(v1: Int, k: Int): Int =
    if k <= 0 then v1 + g0 - g1
    else
      g0 = g0 + 3
      g1 = (g1 * 2) - 6
      stageB(v1 + 1, k - 1)
  def postState(mid: Int, y: Int): Int =
    g0 = g0 + mid + 3
    g1 = (g1 * 2) + y
    (mid * 3) + g0 + g1 + (y * (-1))
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    g0 = 12
    g1 = (-1)
    val v1 = stageA(x)
    val u = stageB(v1, 7)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postState(mid, y)
    (u, mid, out)
