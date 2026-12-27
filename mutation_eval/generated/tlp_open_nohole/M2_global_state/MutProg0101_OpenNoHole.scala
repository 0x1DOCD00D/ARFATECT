package arfatect.mut.onh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0101_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 7); case false => ((U < 20) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 4] + 14) }) }
  type StageA[X <: Int, G0 <: Int, G1 <: Int] <: St2[Int, Int, Int] = Tuple1[(G0 + X) * 3] match { case Tuple1[ng0] => ((ng0 > 0) match { case true => St2[(ng0 + (G1 + 4)) + 6, ng0, G1 + 4]; case false => St2[(ng0 + (G1 - 1)) + 6, ng0, G1 - 1] }) }
  type StageB[V1 <: Int, K <: Int, G0 <: Int, G1 <: Int] <: St2[Int, Int, Int] = (K <= 0) match { case true => St2[(V1 + G0) - G1, G0, G1]; case false => StageB[V1 + 1, K - 1, G0 + 1, (G1 * 1) - 6] }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 4)) + ((G1 * 2) + Y)) + (Y * 2)
  type MainOpen[X <: Int, Y <: Int] <: Int = StageA[X, 10, 3] match { case St2[v1, g0a, g1a] => StageB[v1, 9, g0a, g1a] match { case St2[u, g0b, g1b] => PostState[LibV1[u], Y, g0b, g1b] } }
  val check0 = summon[MainOpen[1, (-5)] =:= 137]
  val check1 = summon[MainOpen[1, 13] =:= 191]
  val check2 = summon[MainOpen[1, 15] =:= 197]
