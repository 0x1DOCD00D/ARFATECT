package arfatect.mut.vlp.M2_global_state

object MutProg0119_VLP:
  def libV1(u: Int): Int = if u > (-2) then (u * 2) - 15 else (u * 1) + 6
  def libRef(u: Int): Int = ((if u > (-2) then (u * 2) - 15 else (u * 1) + 6) + 8) - 8
  def libMut(u: Int): Int = (if u > (-2) then (u * 2) - 15 else (u * 1) + 6) + 1
  private var g0: Int = 5
  private var g1: Int = 12
  def stageA(x: Int): Int =
    g0 = (g0 + x) * 2
    if g0 > 5 then g1 = g1 + 7 else g1 = g1 - 1
    g0 + g1 + 7
  def stageB(v1: Int, k: Int): Int =
    if k <= 0 then v1 + g0 - g1
    else
      g0 = g0 + 5
      g1 = (g1 * 1) - 6
      stageB(v1 + 1, k - 1)
  def postState(mid: Int, y: Int): Int =
    g0 = g0 + mid + 1
    g1 = (g1 * 2) + y
    (mid * 3) + g0 + g1 + (y * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    g0 = 5
    g1 = 12
    val v1 = stageA(x)
    val u = stageB(v1, 4)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postState(mid, y)
    (u, mid, out)
