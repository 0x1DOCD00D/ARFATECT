package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0009_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0009_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 3) * 5), 2] - 7) + 3) - 3)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= (-62)]
