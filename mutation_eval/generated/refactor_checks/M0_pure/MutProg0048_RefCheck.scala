package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0048_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0048_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-4)) match { case true => (U + 9); case false => ((U < 7) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 2] + 8) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 4) - 4
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 147]
