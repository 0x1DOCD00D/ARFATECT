package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0002_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0002_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 2) * 3), 3] - (-3)) + (-2))
  val mutCheck = summon[Rtlo[LibMut, 0] =:= (-230)]
