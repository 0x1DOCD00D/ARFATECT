package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0222_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0222_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-1)) match { case true => (U + 3); case false => ((U < 15) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 2] + 7) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 1080]
