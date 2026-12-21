package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0030_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0030_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 5), 11] * 4) + 6) + 2) - 2)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 73]
