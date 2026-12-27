package arfatect.mut.vlp.M2_global_state

object MutProg0112_VLP:
  def libV1(u: Int): Int = if u < 1 then u + 10 else if u < 18 then (u * 2) - 2 else (u / 4) + 12
  def libRef(u: Int): Int = ((if u < 1 then u + 10 else if u < 18 then (u * 2) - 2 else (u / 4) + 12) + 3) - 3
  def libMut(u: Int): Int = (if u < 1 then u + 10 else if u < 18 then (u * 2) - 2 else (u / 4) + 12) + 2
  private var g0: Int = 5
  private var g1: Int = (-4)
  def stageA(x: Int): Int =
    g0 = (g0 + x) * 2
    if g0 > 4 then g1 = g1 + 9 else g1 = g1 - 1
    g0 + g1 + 5
  def stageB(v1: Int, k: Int): Int =
    if k <= 0 then v1 + g0 - g1
    else
      g0 = g0 + 5
      g1 = (g1 * 1) - 6
      stageB(v1 + 1, k - 1)
  def postState(mid: Int, y: Int): Int =
    g0 = g0 + mid + 3
    g1 = (g1 * 1) + y
    (mid * 3) + g0 + g1 + (y * 2)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    g0 = 5
    g1 = (-4)
    val v1 = stageA(x)
    val u = stageB(v1, 8)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postState(mid, y)
    (u, mid, out)
