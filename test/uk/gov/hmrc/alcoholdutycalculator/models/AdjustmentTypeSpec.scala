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

package uk.gov.hmrc.alcoholdutycalculator.models

import play.api.libs.json.{JsError, JsNumber, JsString, JsSuccess, Json}
import uk.gov.hmrc.alcoholdutycalculator.base.SpecBase
import uk.gov.hmrc.alcoholdutycalculator.models.AdjustmentType.*

class AdjustmentTypeSpec extends SpecBase {
  "AdjustmentType must" - {
    "contain all values" in {
      AdjustmentType.values.toSeq mustBe Seq(
        Underdeclaration,
        Overdeclaration,
        Spoilt,
        RepackagedDraughtProducts,
        Drawback
      )
    }

    "serialise to json" in
      AdjustmentType.values.foreach { value =>
        Json.toJson[AdjustmentType](value) mustBe JsString(value.toString)
      }

    "deserialise from json" in
      AdjustmentType.values.foreach { value =>
        JsString(value.toString).validate[AdjustmentType] mustBe JsSuccess(value)
      }

    "return an error for an invalid value" in {
      JsString("Unknown").validate[AdjustmentType] mustBe JsError("Invalid Adjustment Type")
    }

    "return an error for a non-string value" in {
      JsNumber(1).validate[AdjustmentType] mustBe JsError("Invalid Adjustment Type")
    }
  }
}
