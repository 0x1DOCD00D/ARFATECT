/** Bug 02: Type-system unsoundness (ClassCastException, 0 warnings, 0 casts)
  * in singleton type patterns for unbounded type parameters and opaque types.
  *
  * Root cause: dotty.tools.dotc.ast.tpd.isInstance checks
  * `tp.widen.derivesFrom(defn.ObjectClass)`; for an unbounded type parameter `T`
  * or unbounded `opaque type`, this returns false and emits structural `==`
  * instead of reference `eq` or a runtime type check, without [E092] warnings.
  */
object Bug02_Vault:
  opaque type SecretList = List[Int]
  val key: SecretList = List(1, 2, 3)
  def consZero(s: SecretList): List[Int] = 0 :: s

object Bug02_GenericOpaqueSingletonSoundness:
  def coerce[T](witness: T, candidate: Any): T = candidate match
    case matched: witness.type => matched
    case _                     => sys.error("no match")

  def forgeOpaque(candidate: Any): Bug02_Vault.SecretList = candidate match
    case matched: Bug02_Vault.key.type => matched
    case _                             => sys.error("no match")

  def main(args: Array[String]): Unit =
    val mode = if args.nonEmpty then args(0) else "generic"
    mode match
      case "generic" =>
        // Compiles cleanly under -Wall -Werror; crashes with ClassCastException:
        // scala.collection.immutable.Vector1 cannot be cast to scala.collection.immutable.List
        val xs: List[Int] = coerce[List[Int]](List(1, 2, 3), Vector(1, 2, 3))
        println(0 :: xs)
      case "opaque" =>
        // Breaks opaque type encapsulation outside Bug02_Vault and throws ClassCastException:
        val forged: Bug02_Vault.SecretList = forgeOpaque(Vector(1, 2, 3))
        println(Bug02_Vault.consZero(forged))
      case _ =>
        sys.error(s"unknown mode: $mode")
