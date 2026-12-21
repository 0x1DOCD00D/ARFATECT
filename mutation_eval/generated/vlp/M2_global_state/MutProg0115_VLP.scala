package arfatect.mut.vlp.M2_global_state

object MutProg0115_VLP:
  def libV1(u: Int): Int = if u > 18 then (u * 2) - 5 else (u * 1) + 9
  def libRef(u: Int): Int = ((if u > 18 then (u * 2) - 5 else (u * 1) + 9) + 6) - 6
  def libMut(u: Int): Int = (if u > 18 then (u * 2) - 5 else (u * 1) + 9) + 3
  private var g0: Int = 8
  private var g1: Int = 4
  def stageA(x: Int): Int =
    g0 = (g0 + x) * 3
    if g0 > 0 then g1 = g1 + 8 else g1 = g1 - 1
    g0 + g1 + 5
  def stageB(v1: Int, k: Int): Int =
    if k <= 0 then v1 + g0 - g1
    else
      g0 = g0 + 3
      g1 = (g1 * 1) - 1
      stageB(v1 + 1, k - 1)
  def postState(mid: Int, y: Int): Int =
    g0 = g0 + mid + 4
    g1 = (g1 * 2) + y
    (mid * 2) + g0 + g1 + (y * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    g0 = 8
    g1 = 4
    val v1 = stageA(x)
    val u = stageB(v1, 4)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postState(mid, y)
    (u, mid, out)
