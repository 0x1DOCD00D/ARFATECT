package arfatect.mut.ch.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0144_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < 3) match { case true => (U + 9); case false => ((U < 17) match { case true => ((U * 3) - 6); case false => (SafeDiv[U, 4] + 4) }) }
  type StageA[X <: Int, G0 <: Int, G1 <: Int] <: St2[Int, Int, Int] = Tuple1[(G0 + X) * 2] match { case Tuple1[ng0] => ((ng0 > 0) match { case true => St2[(ng0 + (G1 + 6)) + 5, ng0, G1 + 6]; case false => St2[(ng0 + (G1 - 1)) + 5, ng0, G1 - 1] }) }
  type StageB[V1 <: Int, K <: Int, G0 <: Int, G1 <: Int] <: St2[Int, Int, Int] = (K <= 0) match { case true => St2[(V1 + G0) - G1, G0, G1]; case false => StageB[V1 + 1, K - 1, G0 + 3, (G1 * 1) - 4] }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 6)) + ((G1 * 2) + Y)) + (Y * (-1))
  type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = StageA[X, 10, (-2)] match { case St2[v1, g0a, g1a] => StageB[v1, 5, g0a, g1a] match { case St2[u, g0b, g1b] => PostState[Lib[u], Y, g0b, g1b] } }
  type MainClosedH = MainOpenH[LibV1, 8, (-7)]
  val check0 = summon[MainClosedH =:= 124]
