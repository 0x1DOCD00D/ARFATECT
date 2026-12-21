package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0023_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0023_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 14) * 3), 2] - 9) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, 3] =:= 319]
