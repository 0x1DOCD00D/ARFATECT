package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0039_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0039_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 1) match { case true => (U + 8); case false => ((U < 17) match { case true => ((U * 2) - 8); case false => (SafeDiv[U, 3] + 5) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 336]
