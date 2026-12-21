package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0049_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0049_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 10), 9] * 4) + (-5)) + 4) - 4)
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= (-18)]
