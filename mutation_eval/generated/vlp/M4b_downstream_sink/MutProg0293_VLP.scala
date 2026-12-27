package arfatect.mut.vlp.M4b_downstream_sink

import java.util.concurrent.atomic.AtomicInteger
import scala.collection.mutable

object MutProg0293_VLP:
  def libV1(u: Int): Int = if u < 5 then u + 3 else if u < 13 then (u * 2) - 3 else (u / 4) + 3
  def libRef(u: Int): Int = ((if u < 5 then u + 3 else if u < 13 then (u * 2) - 3 else (u / 4) + 3) + 8) - 8
  def libMut(u: Int): Int = (if u < 5 then u + 3 else if u < 13 then (u * 2) - 3 else (u / 4) + 3) + 4
  def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc else if (acc % 3) == 0 then prepRec(k - 1, (acc + k) + 2) else prepRec(k - 1, acc - 4)
  def prep(x: Int): Int = { val r = prepRec(18, (x * 1) + 5); r + (r / 3) }
  def downstreamSink(mid: Int, y: Int): Int =
    val counter = new AtomicInteger(3 + mid)
    val tbl = mutable.HashMap.empty[Int, Int]
    val buf = mutable.ArrayBuffer.empty[Int]
    var i = 0
    while i < 6 do
      val k = (mid + y + i * 5) % 11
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
