package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0098_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0098_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 10); case false => ((U < 3) match { case true => ((U * 2) - 1); case false => (SafeDiv[U, 3] + 7) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 4) - 4
  val refCheck0 = summon[Rtlo[LibRef, (-3)] =:= 21]
