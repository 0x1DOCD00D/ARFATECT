package arfatect.mut.vlp.M4a_upstream_shell

import java.util.concurrent.atomic.AtomicInteger
import scala.collection.mutable

object MutProg0231_VLP:
  def libV1(u: Int): Int = if u < (-2) then u + 6 else if u < 10 then (u * 3) - 7 else (u / 4) + 13
  def libRef(u: Int): Int = ((if u < (-2) then u + 6 else if u < 10 then (u * 3) - 7 else (u / 4) + 13) + 4) - 4
  def libMut(u: Int): Int = (if u < (-2) then u + 6 else if u < 10 then (u * 3) - 7 else (u / 4) + 13) + 2
  def upstreamShell(x: Int): Int =
    val counter = new AtomicInteger(7)
    val tbl = mutable.HashMap.empty[Int, Int]
    val buf = mutable.ArrayBuffer.empty[Int]
    var i = 0
    while i < 8 do
      val k = (x + i * 6) % 11
      val prev = tbl.getOrElse(k, counter.get())
      val next = counter.addAndGet(prev + i + 1)
      tbl.update(k, next)
      buf += next
      i += 1
    buf.foldLeft(counter.get())((acc, v) => (acc ^ v) + (v % 17))
  def post(mid: Int, y: Int): Int = if (mid + y) > (-2) then ((mid * 3) + (y * 1)) + 6 else ((mid * 1) - (y % 5)) + 4
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = upstreamShell(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = post(mid, y)
    (u, mid, out)
