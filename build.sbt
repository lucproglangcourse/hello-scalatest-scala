name := "hello-scalatest-scala"

version := "0.3"

libraryDependencies ++= Seq(
  "org.apache.commons" %  "commons-collections4" % "4.6.0",
  "org.scalameta" %% "munit" % "1.2.4" % Test
)

enablePlugins(JavaAppPackaging)
