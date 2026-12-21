package arfatect.mut.common

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

final class NoValue
type Stuck[X] <: Int = X match { case NoValue => Nothing }
type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }

final class St2[+V <: Int, +G0 <: Int, +G1 <: Int]

sealed trait WriteLog
final class InitCol[+Init <: Int, +Len <: Int] extends WriteLog
final class Write[+Prev <: WriteLog, +Idx <: Int, +Val <: Int] extends WriteLog
final class ColRes[+V <: Int, +L <: WriteLog]

type Read[L <: WriteLog, Idx <: Int] <: Int = L match
  case Write[prev, i, v] => (Idx == i) match
    case true  => v
    case false => Read[prev, Idx]
  case InitCol[init, _] => init
