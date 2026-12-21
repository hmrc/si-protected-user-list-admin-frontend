import sbt.*

object AppDependencies {
  private val bootstrapVersion = "10.10.0"
  private val scalaTestPlusVersion = "3.2.19.0"
  private val lz4JavaVersion = "1.16.0"
  private val amqpClientVersion = "5.39.0"

  // Keep transitive dependencies at the versions required by the security catalogue.
  val overrides: Seq[ModuleID] = Seq(
    "at.yawk.lz4"  % "lz4-java"    % lz4JavaVersion,
    "com.rabbitmq" % "amqp-client" % amqpClientVersion
  )

  private val compile = Seq(
    "uk.gov.hmrc" %% "bootstrap-frontend-play-30"            % bootstrapVersion,
    "uk.gov.hmrc" %% "play-frontend-hmrc-play-30"            % "13.19.0",
    "uk.gov.hmrc" %% "play-conditional-form-mapping-play-30" % "3.5.0"
  )

  private val test = Seq(
    "uk.gov.hmrc"                  %% "bootstrap-test-play-30"          % bootstrapVersion,
    "uk.gov.hmrc"                  %% "domain-test-play-30"             % "13.0.0",
    "org.scalatestplus"            %% "scalacheck-1-18"                 % scalaTestPlusVersion
  ).map(_ % Test)

  def apply(): Seq[ModuleID] = compile ++ test
}
