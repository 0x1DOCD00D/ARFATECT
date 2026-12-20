package client
import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
// the promoted client; the library and the price service are holes (type-constructor parameters)
object Client:
  type Subtotal[Price[_ <: String] <: Int, Cart <: Tuple] <: Int = Cart match
    case EmptyTuple => 0
    case ((sku, q) *: t) => (q == 0) match
      case true => Subtotal[Price, t]
      case false => (Price[sku] * q) + Subtotal[Price, t]
  type Net[Discount[_ <: Int, _ <: Int] <: Int, Voucher[_ <: Int, _ <: Int] <: Int, Sum <: Int] <: Int =
    Tuple1[Discount[Sum, 10]] match
      case Tuple1[p] => (p < 950) match
        case true => p
        case false => Voucher[p, 50]
  type Checkout[Price[_ <: String] <: Int, Discount[_ <: Int, _ <: Int] <: Int, Voucher[_ <: Int, _ <: Int] <: Int, Cart <: Tuple, S <: Int] =
    Net[Discount, Voucher, Subtotal[Price, Cart]] + S
  type Main[Price[_ <: String] <: Int, Discount[_ <: Int, _ <: Int] <: Int, Voucher[_ <: Int, _ <: Int] <: Int, Cart <: Tuple, S <: Int] =
    Checkout[Price, Discount, Voucher, Cart, S] <= 950
  type PriceModel[K0 <: String] <: Int = K0 match { case "A" => 30; case "C" => 20 }
  type Cart = (("A", 20), ("B", 0), ("C", 20))
