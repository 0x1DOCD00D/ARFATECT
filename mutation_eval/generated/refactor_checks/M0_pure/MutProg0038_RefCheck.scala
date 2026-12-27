package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0038_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0038_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 3) * 3), 3] - 4) + 5) - 5)
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= (-34)]
