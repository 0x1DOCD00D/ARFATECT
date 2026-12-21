package arfatect.mut.vlp.M2_global_state

object MutProg0132_VLP:
  def libV1(u: Int): Int = if u < 2 then u + 3 else if u < 20 then (u * 2) - 6 else (u / 2) + 3
  def libRef(u: Int): Int = ((if u < 2 then u + 3 else if u < 20 then (u * 2) - 6 else (u / 2) + 3) + 2) - 2
  def libMut(u: Int): Int = (if u < 2 then u + 3 else if u < 20 then (u * 2) - 6 else (u / 2) + 3) + (-2)
  private var g0: Int = 4
  private var g1: Int = (-2)
  def stageA(x: Int): Int =
    g0 = (g0 + x) * 2
    if g0 > 15 then g1 = g1 + 3 else g1 = g1 - 1
    g0 + g1 + 6
  def stageB(v1: Int, k: Int): Int =
    if k <= 0 then v1 + g0 - g1
    else
      g0 = g0 + 5
      g1 = (g1 * 1) - 1
      stageB(v1 + 1, k - 1)
  def postState(mid: Int, y: Int): Int =
    g0 = g0 + mid + 2
    g1 = (g1 * 2) + y
    (mid * 2) + g0 + g1 + (y * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    g0 = 4
    g1 = (-2)
    val v1 = stageA(x)
    val u = stageB(v1, 8)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postState(mid, y)
    (u, mid, out)
