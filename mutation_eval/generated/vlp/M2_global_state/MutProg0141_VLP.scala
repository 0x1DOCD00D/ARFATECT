package arfatect.mut.vlp.M2_global_state

object MutProg0141_VLP:
  def libV1(u: Int): Int = if u > 2 then (u * 2) - 2 else (u * 1) + 4
  def libRef(u: Int): Int = ((if u > 2 then (u * 2) - 2 else (u * 1) + 4) + 5) - 5
  def libMut(u: Int): Int = (if u > 2 then (u * 2) - 2 else (u * 1) + 4) + 1
  private var g0: Int = (-2)
  private var g1: Int = 7
  def stageA(x: Int): Int =
    g0 = (g0 + x) * 2
    if g0 > 2 then g1 = g1 + 6 else g1 = g1 - 1
    g0 + g1 + 2
  def stageB(v1: Int, k: Int): Int =
    if k <= 0 then v1 + g0 - g1
    else
      g0 = g0 + 3
      g1 = (g1 * 2) - 6
      stageB(v1 + 1, k - 1)
  def postState(mid: Int, y: Int): Int =
    g0 = g0 + mid + 2
    g1 = (g1 * 1) + y
    (mid * 2) + g0 + g1 + (y * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    g0 = (-2)
    g1 = 7
    val v1 = stageA(x)
    val u = stageB(v1, 6)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postState(mid, y)
    (u, mid, out)
