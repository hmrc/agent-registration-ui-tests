package uk.gov.hmrc.ui.pages.agentregistration.common.application

import org.openqa.selenium.By
import uk.gov.hmrc.ui.pages.BasePage
import uk.gov.hmrc.ui.utils.AppConfig

object DeleteApplicationPage
extends BasePage:
  
  override val path: String = "/agent-registration/apply/delete-application"
  override val baseUrl: String = AppConfig.baseUrlAgentRegistrationFrontend

  inline def assertPageIsDisplayed(): Unit = eventually:
    getCurrentUrl should include(url)

  private val pageHeading = By.cssSelector("h1.govuk-heading-l")
  private val yesRadioButton = By.id("confirmDeleteApplication")
  private val noRadioButton = By.id("confirmDeleteApplication-2")

  def assertPageHeading(): Unit = eventually:
    getText(pageHeading).trim shouldBe "Delete your application"
  def selectYes(): Unit = click(yesRadioButton)
  def selectNo(): Unit = click(noRadioButton)


