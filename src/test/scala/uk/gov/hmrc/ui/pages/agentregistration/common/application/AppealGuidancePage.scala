package uk.gov.hmrc.ui.pages.agentregistration.common.application

import org.openqa.selenium.By
import uk.gov.hmrc.ui.pages.BasePage
import uk.gov.hmrc.ui.utils.AppConfig

object AppealGuidancePage
extends BasePage:

  override val path: String = "/guidance/if-you-disagree-with-hmrcs-decision-about-your-tax-adviser-registration"
  override val baseUrl: String = AppConfig.baseUrlAgentRegistrationFrontend

  inline def assertPageIsDisplayed(): Unit = eventually:
    getCurrentUrl should include(url)

  private val pageHeading = By.cssSelector("h1.govuk-heading-l")

  def assertPageHeading(): Unit = eventually:
    getText(pageHeading).trim shouldBe "If you disagree with HMRC's decision about your tax adviser registration"
