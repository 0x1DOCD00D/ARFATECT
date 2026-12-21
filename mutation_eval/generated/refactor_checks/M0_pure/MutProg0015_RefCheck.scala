package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0015_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0015_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 4), 9] * 3) + (-5)) + 9) - 9)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 6]
