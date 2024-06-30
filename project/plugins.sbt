Seq(
  "com.eed3si9n"   % "sbt-assembly" % "2.2.0",
  "org.scalameta"  % "sbt-scalafmt" % "2.5.2",
  "ch.epfl.scala"  % "sbt-scalafix" % "0.12.1"
).map(addSbtPlugin)
