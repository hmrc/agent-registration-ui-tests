package uk.gov.hmrc.ui.pages.agentregistration.common.application

import org.openqa.selenium.By
import uk.gov.hmrc.ui.pages.BasePage
import uk.gov.hmrc.ui.utils.AppConfig

object ApplicationResultExpiredPage
extends BasePage:

  override val path: String = "/agent-registration/apply/expired/application-result-expired"
  override val baseUrl: String = AppConfig.baseUrlAgentRegistrationFrontend

  inline def assertPageIsDisplayed(): Unit = eventually:
    getCurrentUrl should include(url)

  private val pageHeading = By.cssSelector("h1.govuk-heading-l")
  private val deleteAndApplyAgainButton = By.linkText("Delete and apply again")
  private val finishAndSignOutLink = By.linkText("Finish and sign out")
  private val reviewOrAppealDecisionLink = By.linkText("request a review or appeal the decision (opens in new tab)")

  def assertPageHeading(): Unit = eventually:
    getText(pageHeading).trim shouldBe "You cannot make changes to this application"

  def clickDeleteAndApplyAgain(): Unit = click(deleteAndApplyAgainButton)

  def clickFinishAndSignOut(): Unit = click(finishAndSignOutLink)

  def clickReviewOrAppealDecisionLink(): Unit = click(reviewOrAppealDecisionLink)
