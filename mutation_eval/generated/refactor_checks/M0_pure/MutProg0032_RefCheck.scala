package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0032_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0032_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 2) match { case true => ((U * (-2)) - 5); case false => ((U * 1) + 4) }
  type LibRef[U <: Int] = (LibRefBase[U] + 6) - 6
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= (-414)]
