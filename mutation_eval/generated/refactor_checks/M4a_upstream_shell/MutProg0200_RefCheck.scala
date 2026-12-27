package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0200_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0200_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 24) match { case true => ((U * 3) - 8); case false => ((U * 1) + 10) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= (-8143)]
