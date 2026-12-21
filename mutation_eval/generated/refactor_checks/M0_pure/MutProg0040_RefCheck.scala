package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0040_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0040_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 11) match { case true => ((U * (-2)) - 10); case false => ((U * 3) + 1) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, (-4)] =:= (-152)]
