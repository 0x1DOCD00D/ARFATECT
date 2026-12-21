package arfatect.mut.vlp.M2_global_state

object MutProg0135_VLP:
  def libV1(u: Int): Int = ((((u * 3) + 1) % 7) * 3) + (-4)
  def libRef(u: Int): Int = ((((((u * 3) + 1) % 7) * 3) + (-4)) + 6) - 6
  def libMut(u: Int): Int = (((((u * 3) + 1) % 7) * 3) + (-4)) + (-3)
  private var g0: Int = 12
  private var g1: Int = 7
  def stageA(x: Int): Int =
    g0 = (g0 + x) * 2
    if g0 > (-2) then g1 = g1 + 6 else g1 = g1 - 1
    g0 + g1 + 4
  def stageB(v1: Int, k: Int): Int =
    if k <= 0 then v1 + g0 - g1
    else
      g0 = g0 + 5
      g1 = (g1 * 1) - 6
      stageB(v1 + 1, k - 1)
  def postState(mid: Int, y: Int): Int =
    g0 = g0 + mid + 4
    g1 = (g1 * 1) + y
    (mid * 3) + g0 + g1 + (y * (-1))
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    g0 = 12
    g1 = 7
    val v1 = stageA(x)
    val u = stageB(v1, 8)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postState(mid, y)
    (u, mid, out)
