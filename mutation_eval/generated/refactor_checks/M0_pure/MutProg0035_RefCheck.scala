package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0035_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0035_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 25) match { case true => ((U * (-2)) - 4); case false => ((U * 1) + 10) }
  type LibRef[U <: Int] = (LibRefBase[U] + 9) - 9
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= (-491)]
