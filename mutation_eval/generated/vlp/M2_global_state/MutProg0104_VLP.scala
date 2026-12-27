package arfatect.mut.vlp.M2_global_state

object MutProg0104_VLP:
  def libV1(u: Int): Int = if u < (-2) then u + 7 else if u < 3 then (u * 2) - 3 else (u / 3) + 12
  def libRef(u: Int): Int = ((if u < (-2) then u + 7 else if u < 3 then (u * 2) - 3 else (u / 3) + 12) + 6) - 6
  def libMut(u: Int): Int = (if u < (-2) then u + 7 else if u < 3 then (u * 2) - 3 else (u / 3) + 12) + 2
  private var g0: Int = 10
  private var g1: Int = 1
  def stageA(x: Int): Int =
    g0 = (g0 + x) * 3
    if g0 > (-1) then g1 = g1 + 9 else g1 = g1 - 1
    g0 + g1 + 1
  def stageB(v1: Int, k: Int): Int =
    if k <= 0 then v1 + g0 - g1
    else
      g0 = g0 + 1
      g1 = (g1 * 2) - 6
      stageB(v1 + 1, k - 1)
  def postState(mid: Int, y: Int): Int =
    g0 = g0 + mid + 5
    g1 = (g1 * 1) + y
    (mid * 3) + g0 + g1 + (y * 1)
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    g0 = 10
    g1 = 1
    val v1 = stageA(x)
    val u = stageB(v1, 10)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = postState(mid, y)
    (u, mid, out)
