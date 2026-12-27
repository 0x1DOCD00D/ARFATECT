package arfatect.mut.vlp.M4b_downstream_sink

import java.util.concurrent.atomic.AtomicInteger
import scala.collection.mutable

object MutProg0250_VLP:
  def libV1(u: Int): Int = if u < (-1) then u + 8 else if u < 11 then (u * 2) - 9 else (u / 4) + 9
  def libRef(u: Int): Int = ((if u < (-1) then u + 8 else if u < 11 then (u * 2) - 9 else (u / 4) + 9) + 3) - 3
  def libMut(u: Int): Int = (if u < (-1) then u + 8 else if u < 11 then (u * 2) - 9 else (u / 4) + 9) + (-2)
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 6) else prepRec(k - 1, acc - 3)
  def prep(x: Int): Int = { val r = prepRec(13, (x * 1) + (-1)); r + (r / 3) }
  def downstreamSink(mid: Int, y: Int): Int =
    val counter = new AtomicInteger(5 + mid)
    val tbl = mutable.HashMap.empty[Int, Int]
    val buf = mutable.ArrayBuffer.empty[Int]
    var i = 0
    while i < 8 do
      val k = (mid + y + i * 11) % 11
      val prev = tbl.getOrElse(k, mid - y)
      val next = counter.addAndGet(prev + i + 2)
      tbl.update(k, next)
      buf += next
      i += 1
    buf.foldLeft(counter.get())((acc, v) => (acc + v) ^ (mid + y))
  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =
    val u = prep(x)
    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)
    val out = downstreamSink(mid, y)
    (u, mid, out)
