name := "hello-scalatest-scala"
version := "0.3"
scalaVersion := "3.9.0"

scalacOptions ++= Seq(
  "-deprecation",
  "-feature",
  "-unchecked",
  "-language:strictEquality",
  "-Wunused:all",
  "-Wvalue-discard",
  "-Wnonunit-statement",
  "-Yexplicit-nulls",
  "-Wsafe-init"
) ++ Option.when(sys.env.contains("CI"))("-Werror")

libraryDependencies ++= Seq(
  "org.apache.commons" %  "commons-collections4" % "4.6.0",
  "org.scalameta" %% "munit" % "1.2.4" % Test
)

enablePlugins(JavaAppPackaging)
