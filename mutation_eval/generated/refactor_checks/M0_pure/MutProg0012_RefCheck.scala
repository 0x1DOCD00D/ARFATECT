package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0012_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0012_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 18) match { case true => ((U * (-2)) - 3); case false => ((U * 2) + 6) }
  type LibRef[U <: Int] = (LibRefBase[U] + 2) - 2
  val refCheck0 = summon[Rtlo[LibRef, (-1)] =:= (-24)]
