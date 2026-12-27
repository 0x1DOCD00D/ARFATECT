package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0043_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0043_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 5) match { case true => ((U * (-2)) - 8); case false => ((U * 2) + 9) }
  type LibRef[U <: Int] = (LibRefBase[U] + 4) - 4
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= (-1129)]
