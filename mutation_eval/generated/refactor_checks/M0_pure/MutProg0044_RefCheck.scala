package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0044_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0044_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 11), 7] * 4) + 5) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, (-1)] =:= (-23)]
