package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0237_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0237_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 4) match { case true => (U + 6); case false => ((U < 21) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 3] + 14) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 2) - 2
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 120219]
