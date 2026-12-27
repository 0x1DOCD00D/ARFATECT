package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0002_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 2) * 3), 3] - (-3))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 1) match { case true => (((M * (-1)) + (Y * 1)) + (-6)); case false => (((M * 1) - SafeMod[Y, 2]) + 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[219], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= (-230)]
  val rtloCheck1 = summon[Rtlo[LibV1, 1] =:= (-229)]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= (-224)]
