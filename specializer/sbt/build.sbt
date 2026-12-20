ThisBuild / scalaVersion := "3.7.4"
name := "obligations"
// observe the exact invalidation set: never fall back to "recompile everything"
incOptions := incOptions.value.withRecompileAllFraction(1.0)
