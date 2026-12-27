package arfatect.mut.vlp.M4a_upstream_shell

import java.util.concurrent.atomic.AtomicInteger
import scala.collection.mutable

object MutProg0245_VLP:
  def libV1(u: Int): Int = ((((u * 3) + 3) % 9) * 2) + 1
  def libRef(u: Int): Int = ((((((u * 3) + 3) % 9) * 2) + 1) + 7) - 7
  def libMut(u: Int): Int = (((((u * 3) + 3) % 9) * 2) + 1) + 3
  def upstreamShell(x: Int): Int =
    val counter = new AtomicInteger(17)
    val tbl = mutable.HashMap.empty[Int, Int]
    val buf = mutable.ArrayBuffer.empty[Int]
    var i = 0
    while i < 14 do
      val k = (x + i * 2) % 7
      val prev = tbl.getOrElse(k, counter.get())
      val next = counter.addAndGet(prev + i + 1)
      tbl.update(k, next)
      buf += next
      i += 1
    buf.foldLeft(counter.get())((acc, v) => (acc ^ v) + (v % 17))
  def post(mid: Int, y: Int): Int = if (mid + y) > 8 then ((mid * 2) + (y * 2)) + 5 else ((mid * 2) - (y % 3)) + 7
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = upstreamShell(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
