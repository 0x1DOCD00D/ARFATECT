package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0213_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0213_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 10) * 3), 2] - (-3)) + 3)
  val mutCheck = summon[Rtlo[LibMut, 3] =:= (-11284)]
