package uk.gov.hmrc.ui.pages.agentregistration.common.application

import org.openqa.selenium.By
import uk.gov.hmrc.ui.pages.BasePage
import uk.gov.hmrc.ui.utils.AppConfig

object ProvideDetailsStartPage
extends BasePage:

  override val path: String = "/agent-registration/provide-details/start"
  override val baseUrl: String = AppConfig.baseUrlAgentRegistrationFrontend

  inline def assertPageIsDisplayed(): Unit = eventually:
    getCurrentUrl should include(url)

  private val pageHeading = By.cssSelector("h1.govuk-heading-l")
  private val finishAndSignOutLink = By.linkText("Finish and sign out")

  def assertPageHeading(): Unit = eventually:
    getText(pageHeading).trim shouldBe "Application has expired"

  def clickFinishAndSignOut(): Unit = click(finishAndSignOutLink)
