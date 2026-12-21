package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0240_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0240_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 5) match { case true => (U + 4); case false => ((U < 13) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 2] + 8) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 3274]
