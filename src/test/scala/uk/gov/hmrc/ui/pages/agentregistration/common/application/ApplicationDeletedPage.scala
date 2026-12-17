package uk.gov.hmrc.ui.pages.agentregistration.common.application

import org.openqa.selenium.By
import uk.gov.hmrc.ui.pages.BasePage
import uk.gov.hmrc.ui.utils.AppConfig

object ApplicationDeletedPage
extends BasePage:
  
  override val path: String = "/agent-registration/application-deleted"
  override val baseUrl: String = AppConfig.baseUrlAgentRegistrationFrontend

  inline def assertPageIsDisplayed(): Unit = eventually:
    getCurrentUrl should include(url)

  private val pageHeading = By.cssSelector("h1.govuk-heading-l")
  private val startNewApplicationLink = By.cssSelector("a.govuk-button[href='/agent-registration/apply']")

  def assertPageHeading(): Unit = eventually:
    getText(pageHeading).trim shouldBe "We have deleted the application"

  def clickStartNewApplicationLink(): Unit = click(startNewApplicationLink)
