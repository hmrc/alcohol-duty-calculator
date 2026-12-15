import sbt.*

object AppDependencies {

  private val bootstrapVersion    = "10.10.0"
  private lazy val logbackVersion = "1.6.8"

  val compile: Seq[ModuleID] = Seq(
    "org.typelevel" %% "cats-core"                 % "2.13.0",
    "uk.gov.hmrc"   %% "bootstrap-backend-play-30" % bootstrapVersion
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% "bootstrap-test-play-30" % bootstrapVersion % Test,
    "org.scalatestplus" %% "scalacheck-1-17"        % "3.2.18.0"       % Test,
    ("com.networknt"     % "json-schema-validator"  % "2.0.8") exclude ("com.fasterxml.jackson.core", "jackson-databind")
  )

  val itDependencies: Seq[Nothing] = Seq.empty

  // Temporary overrides to address CVE-2026-104721.
  // Remove once Play/Bootstrap includes patched Logback dependencies.
  val overrides: Seq[ModuleID] = Seq(
    "ch.qos.logback" % "logback-classic" % logbackVersion,
    "ch.qos.logback" % "logback-core"    % logbackVersion
  )
}
