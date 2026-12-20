import Promoted.*
object OpenResidual:
  def bad[S <: Int] = summon[Residual.OblS[S] =:= true]
