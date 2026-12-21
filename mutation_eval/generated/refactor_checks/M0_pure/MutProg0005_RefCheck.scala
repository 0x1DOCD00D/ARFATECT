package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0005_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0005_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 13) * 3), 3] - (-5)) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, (-1)] =:= (-285)]
