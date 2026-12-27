package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0013_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0013_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 8) * 5), 2] - 8) + 4) - 4)
  val refCheck0 = summon[Rtlo[LibRef, 7] =:= (-10)]
