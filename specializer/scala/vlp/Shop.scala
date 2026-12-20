// The value-level program (VLP) of the running example, with a recorder for the environment facts.
package shop

trait Pricing:                                   // the pricing library, released independently
  def discount(p: Int, d: Int): Int
  def voucher(p: Int, v: Int): Int

object PricingV1 extends Pricing:
  def discount(p: Int, d: Int): Int = p - p * d / 100
  def voucher(p: Int, v: Int): Int = p - v

object PricingV2 extends Pricing:                // the faulty candidate: divides by 1000
  def discount(p: Int, d: Int): Int = p - p * d / 1000
  def voucher(p: Int, v: Int): Int = p - v

trait PriceApi:                                  // a remote service
  def price(sku: String): Int

object RemotePriceApi extends PriceApi:
  private val table = Map("A" -> 30, "B" -> 45, "C" -> 20, "D" -> 70)
  def price(sku: String): Int = table(sku)

class Shop(api: PriceApi, lib: Pricing):
  def subtotal(cart: List[(String, Int)]): Int = cart match
    case Nil => 0
    case (sku, q) :: t =>
      if q == 0 then subtotal(t) else api.price(sku) * q + subtotal(t)
  def net(sum: Int): Int =
    val p = lib.discount(sum, 10)
    if p < 950 then p else lib.voucher(p, 50)
  def checkout(cart: List[(String, Int)], s: Int): Int = net(subtotal(cart)) + s

// The recorder wraps the holes and prints one environment fact per call.
class Recorder(api: PriceApi, lib: Pricing) extends PriceApi, Pricing:
  def price(sku: String): Int = { val r = api.price(sku); println(s"env  price(\"$sku\") = $r"); r }
  def discount(p: Int, d: Int): Int = { val r = lib.discount(p, d); println(s"env  discount($p, $d) = $r"); r }
  def voucher(p: Int, v: Int): Int = { val r = lib.voucher(p, v); println(s"env  voucher($p, $v) = $r"); r }

@main def shopTest(): Unit =
  val cart = List(("A", 20), ("B", 0), ("C", 20))
  for (name, lib) <- List("V1" -> PricingV1, "V2" -> PricingV2) do
    println(s"--- pricing library $name")
    val rec = Recorder(RemotePriceApi, lib)
    val shop = Shop(rec, rec)
    val total = shop.checkout(cart, 30)                  // shipping cost s = 30
    println(s"checkout = $total, assertion (checkout <= 950) = ${total <= 950}")
