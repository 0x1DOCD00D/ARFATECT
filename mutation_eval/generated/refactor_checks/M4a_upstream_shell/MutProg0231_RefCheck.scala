package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0231_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0231_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 6); case false => ((U < 10) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 4] + 13) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 4) - 4
  val refCheck0 = summon[Rtlo[LibRef, 1] =:= 1351]
