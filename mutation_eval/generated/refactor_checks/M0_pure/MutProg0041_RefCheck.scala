package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0041_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0041_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 5) + 6), 9] * 2) + 5) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= (-30)]
