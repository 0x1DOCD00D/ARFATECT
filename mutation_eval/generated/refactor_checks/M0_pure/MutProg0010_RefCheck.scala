package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0010_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0010_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-3)) match { case true => (U + 7); case false => ((U < 7) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 4] + 8) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 9) - 9
  val refCheck0 = summon[Rtlo[LibRef, (-4)] =:= 167]
