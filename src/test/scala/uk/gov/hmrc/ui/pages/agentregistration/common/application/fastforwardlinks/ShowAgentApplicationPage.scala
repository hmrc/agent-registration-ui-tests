/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.ui.pages.agentregistration.common.application.fastforwardlinks

import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import org.scalatest.time.Millis
import org.scalatest.time.Seconds
import org.scalatest.time.Span
import uk.gov.hmrc.ui.pages.EntryPage
import uk.gov.hmrc.ui.pages.PageObject.click
import uk.gov.hmrc.ui.pages.PageObject.findElementsBy
import uk.gov.hmrc.ui.pages.PageObject.getCurrentUrl
import uk.gov.hmrc.ui.pages.PageObject.getText
import uk.gov.hmrc.ui.utils.RichMatchers.*
import uk.gov.hmrc.ui.pages.PageObject.get

object ShowAgentApplicationPage
extends EntryPage:

  private val resultsFileProcessingTimeout = scaled(Span(45, Seconds))
  private val resultsFileProcessingInterval = scaled(Span(200, Millis))

  override val path: String = "/agent-registration/test-only/agent-application-details/"
  override val baseUrl: String = FastForwardLinksPage.baseUrl

  inline def assertPageIsDisplayed(): Unit = eventually:
    getCurrentUrl.startsWith(url) shouldBe true

  private def waitUntilReturnedToApplicationDetailsPage(): Unit = assertPageIsDisplayed()

  private def waitUntilReturnedToApplicationDetailsPage(
    timeoutSpan: Span,
    intervalSpan: Span
  ): Unit =
    eventually(timeout(timeoutSpan), interval(intervalSpan)):
      getCurrentUrl.startsWith(url) shouldBe true

  private def clickAndWaitToReturn(locator: By): Unit =
    assertPageIsDisplayed()
    getCurrentUrl.startsWith(url) shouldBe true
    findElementsBy(locator).nonEmpty shouldBe true
    click(locator)
    waitUntilReturnedToApplicationDetailsPage()

  private def clickAndWaitToReturn(
    locator: By,
    timeoutSpan: Span,
    intervalSpan: Span
  ): Unit =
    assertPageIsDisplayed()
    click(locator)
    waitUntilReturnedToApplicationDetailsPage(timeoutSpan, intervalSpan)
    waitUntilReturnedToApplicationDetailsPage()

  private val goToTaskListLink = By.linkText("Task list page")
  private val applicantLogInLink = By.linkText("Log in as applicant")
  private val individualLogInLink = By.linkText("Log in as individual")
  private val gotToExternalStubLink = By.id("goto-agents-external-stubs")
  private val runRiskingLink = By.linkText("Run risking")
  private val runResultsFileProcessingLink = By.linkText("Run results file processing")
  private val stateValue = By.xpath("//dt[normalize-space()='State']/following-sibling::dd[1]")
  private val chooseEntityFailuresLink = By.linkText("Choose entity failures")
  private val failedFixableLink = By.linkText("failed-fixable")
  private val chooseIndividualFailuresLink = By.linkText("Choose individual failures")
  private val approveEntityLink = By.xpath(
    "//div[@id='entity-minerva-simulator']//a[contains(@href, '/quick/approved') and normalize-space()='approve']"
  )
  private val chooseIndividualFailuresLinksByIndividual = By.xpath(
    "//div[starts-with(@id, 'individual-')]//a[normalize-space()='Choose individual failures']"
  )
  private val individualCards = By.xpath(
    "//div[starts-with(@id, 'individual-') and contains(@class, 'test-only-card') and not(contains(@id, '-minerva-simulator'))]"
  )
  private val approveIndividualLinksByIndividual = By.xpath(
    "//div[starts-with(@id, 'individual-')]//a[contains(@href, '/quick/approved') and normalize-space()='approve']"
  )
  private val internalUserIdValue = By.xpath("//li[contains(normalize-space(), 'Internal user id:')]/code")
  private val provideDetailsLink = By.cssSelector("a[href*='/agent-registration/provide-details/start/']")
  // Grab just the coloured status tag inside each dd, not the trailing "Submitted:" text
  private val stateTag = By.xpath(
    "//dt[normalize-space()='State']/following-sibling::dd[1]//strong"
  )
  private val applicationRiskingOutcomeTag = By.xpath(
    "//dt[normalize-space()='Risking outcome (application)']/following-sibling::dd[1]//strong"
  )
  private val entityRiskingOutcomeTag = By.xpath(
    "//dt[normalize-space()='Risking outcome (entity)']/following-sibling::dd[1]//strong"
  )

  private val expireApplicationNowButton = By.xpath("//button[normalize-space()='Expire application now']")

  private val runExpirySchedulerLink = By.id("quick-nav-run-expiry-scheduler")

  private val endPostExpiryGracePeriodNowButton = By.id("end-post-expiry-grace-period-now")

  private val expireCorrectiveActionNowButton = By.id("expire-corrective-action-now")

  def clickRunExpirySchedulerLink(): Unit = clickAndWaitToReturn(runExpirySchedulerLink)

  def clickExpireApplicationNowButton(): Unit = click(expireApplicationNowButton)

  def clickExpireCorrectiveActionNowButton(): Unit = click(expireCorrectiveActionNowButton)

  def clickEndPostExpiryGracePeriodNowButton(): Unit = click(endPostExpiryGracePeriodNowButton)

  def assertApplicationIsExpired(): Unit = eventually:
    getApplicationStateTag shouldBe "Expired"

  def clickGoToTaskListLink(): Unit =
    assertPageIsDisplayed()
    click(goToTaskListLink)

  def clickLogInAsApplicantLink(): Unit =
    eventually {
      assertPageIsDisplayed()
      findElementsBy(applicantLogInLink).nonEmpty shouldBe true
    }
    click(applicantLogInLink)

  def clickLoginAsIndividualLink(): Unit =
    eventually {
      assertPageIsDisplayed()
      findElementsBy(individualLogInLink).nonEmpty shouldBe true
    }
    click(individualLogInLink)

  def clickGoToExternalStubLink(): Unit = click(gotToExternalStubLink)
  def getInternalUserDetails: (String, String) =
    val rawValue = getText(internalUserIdValue).trim
    val parts = rawValue.split("@")
    require(parts.length == 2, s"Unexpected format for Internal user id: $rawValue")
    val username = parts(0)
    val planetId = parts(1)
    (username, planetId)
  def openForApplicationReference(applicationReference: String): Unit = get(s"$url$applicationReference")
  def clickRunRiskingLink(): Unit = clickAndWaitToReturn(
    runRiskingLink,
    resultsFileProcessingTimeout,
    resultsFileProcessingInterval
  )

  def clickRunResultsFileProcessingLink(): Unit = clickAndWaitToReturn(
    runResultsFileProcessingLink,
    resultsFileProcessingTimeout,
    resultsFileProcessingInterval
  )

  def clickFailedFixableLinkForIndividualName(individualName: String): Unit = eventually {
    val card = individualCardForName(individualName)
    card.findElement(failedFixableLink).click()
  }

  def getApplicationStateText: String = getText(stateValue).replaceAll("\\s+", " ").trim

  def getApplicationStateTag: String = getText(stateTag).replaceAll("\\s+", " ").trim

  def getApplicationRiskingOutcomeTag: String = getText(applicationRiskingOutcomeTag).replaceAll("\\s+", " ").trim

  def getEntityRiskingOutcomeTag: String = getText(entityRiskingOutcomeTag).replaceAll("\\s+", " ").trim

  def assertApplicationOutcomeIsApproved(): Unit = eventually {
    getApplicationStateTag shouldBe "RiskingCompleted"
    getApplicationRiskingOutcomeTag shouldBe "Approved"
  }

  def assertApplicationOutcomeIsFailedNonFixable(): Unit = eventually {
    getApplicationStateTag shouldBe "RiskingCompleted"
    getApplicationRiskingOutcomeTag shouldBe "Failed (non-fixable)"
  }
  def clickChooseEntityFailuresLink(): Unit =
    assertPageIsDisplayed()
    click(chooseEntityFailuresLink)

  def clickChooseIndividualFailuresLink(): Unit =
    assertPageIsDisplayed()
    click(chooseIndividualFailuresLink)

  def clickApproveEntityLink(): Unit = eventually {
    clickAndWaitToReturn(approveEntityLink)
  }

  def hasChooseIndividualFailuresLinksByIndividual: Boolean = findElementsBy(chooseIndividualFailuresLinksByIndividual).nonEmpty
  def numberOfChooseIndividualFailuresLinksByIndividual: Int = findElementsBy(chooseIndividualFailuresLinksByIndividual).size
  def hasApproveIndividualLinksByIndividual: Boolean = findElementsBy(approveIndividualLinksByIndividual).nonEmpty
  def numberOfApproveIndividualLinksByIndividual: Int = findElementsBy(approveIndividualLinksByIndividual).size
  def clickFirstRemainingChooseIndividualFailuresLink(): Unit = eventually {
    findElementsBy(chooseIndividualFailuresLinksByIndividual)
      .headOption
      .getOrElse(
        fail("No remaining 'Choose individual failures' links were found")
      )
      .click()
  }

  def clickFirstRemainingApproveIndividualLink(): Unit = eventually {
    findElementsBy(approveIndividualLinksByIndividual)
      .headOption
      .getOrElse(
        fail("No remaining 'approve' links were found")
      )
      .click()
  }

  private def normaliseWhitespace(value: String): String = value.replaceAll("\\s+", " ").trim

  private def individualNameFromCard(card: WebElement): String = normaliseWhitespace(
    card.findElement(By.xpath(".//dt[normalize-space()='Name']/following-sibling::dd[1]")).getText
  )

  private def individualCardForName(individualName: String): WebElement =
    val matchingCards = findElementsBy(individualCards).filter { card =>
      individualNameFromCard(card) == individualName
    }

    matchingCards match
      case Seq(card) => card
      case Seq() =>
        val availableNames = findElementsBy(individualCards).map(individualNameFromCard).mkString(", ")
        fail(
          s"No individual card found for name '$individualName'. Available names: [$availableNames]"
        )
      case _ => fail(s"Multiple individual cards found for name '$individualName'")

  def clickChooseIndividualFailuresLinkForIndividualName(individualName: String): Unit = eventually {
    val card = individualCardForName(individualName)
    card.findElement(By.linkText("Choose individual failures")).click()
  }

  def clickApproveIndividualLinkForIndividualName(individualName: String): Unit = eventually {
    val card = individualCardForName(individualName)
    card.findElement(By.xpath(".//a[contains(@href, '/quick/approved') and normalize-space()='approve']")).click()
  }

  def clickLoginAsIndividualLinkForIndividualName(individualName: String): Unit = eventually {
    val card = individualCardForName(individualName)
    card.findElement(By.linkText("Log in as individual")).click()
  }

  def clickChooseIndividualFailuresLinkForIndividual(index0: Int): Unit =
    require(index0 >= 0, s"index0 must be >= 0, but was $index0")

    eventually {
      findElementsBy(chooseIndividualFailuresLinksByIndividual)
        .lift(index0)
        .getOrElse(
          fail(
            s"No 'Choose individual failures' link found for individual index $index0. Available links: ${findElementsBy(chooseIndividualFailuresLinksByIndividual).size}"
          )
        )
        .click()
    }
  def clickProvideDetailsLink(): Unit =
    assertPageIsDisplayed()
    click(provideDetailsLink)
