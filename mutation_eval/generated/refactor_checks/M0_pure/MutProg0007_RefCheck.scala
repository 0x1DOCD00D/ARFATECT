package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0007_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0007_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 18) match { case true => ((U * 2) - 5); case false => ((U * 2) + 12) }
  type LibRef[U <: Int] = (LibRefBase[U] + 6) - 6
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= (-99)]
