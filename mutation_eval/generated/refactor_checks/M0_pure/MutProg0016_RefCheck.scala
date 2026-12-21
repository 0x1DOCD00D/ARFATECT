package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0016_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0016_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 16) match { case true => ((U * 2) - 15); case false => ((U * 2) + 8) }
  type LibRef[U <: Int] = (LibRefBase[U] + 8) - 8
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= (-254)]
