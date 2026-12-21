package arfatect.mut.vlp.M4a_upstream_shell

import java.util.concurrent.atomic.AtomicInteger
import scala.collection.mutable

object MutProg0242_VLP:
  def libV1(u: Int): Int = ((((u * 2) + 8) % 9) * 4) + 9
  def libRef(u: Int): Int = ((((((u * 2) + 8) % 9) * 4) + 9) + 5) - 5
  def libMut(u: Int): Int = (((((u * 2) + 8) % 9) * 4) + 9) + (-3)
  def upstreamShell(x: Int): Int =
    val counter = new AtomicInteger(5)
    val tbl = mutable.HashMap.empty[Int, Int]
    val buf = mutable.ArrayBuffer.empty[Int]
    var i = 0
    while i < 12 do
      val k = (x + i * 7) % 11
      val prev = tbl.getOrElse(k, counter.get())
      val next = counter.addAndGet(prev + i + 1)
      tbl.update(k, next)
      buf += next
      i += 1
    buf.foldLeft(counter.get())((acc, v) => (acc ^ v) + (v % 17))
  def post(mid: Int, y: Int): Int = if (mid + y) > 1 then ((mid * (-1)) + (y * 1)) + 9 else ((mid * 1) - (y % 3)) + 0
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = upstreamShell(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
