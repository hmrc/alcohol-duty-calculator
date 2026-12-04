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

import play.api.libs.json.*

enum AdjustmentType {
  case Underdeclaration, Overdeclaration, Spoilt, RepackagedDraughtProducts, Drawback
}

object AdjustmentType {
  implicit val format: Format[AdjustmentType] = new Format[AdjustmentType] {
    def reads(json: JsValue): JsResult[AdjustmentType] = json match {
      case JsString("Underdeclaration")          => JsSuccess(Underdeclaration)
      case JsString("Overdeclaration")           => JsSuccess(Overdeclaration)
      case JsString("Spoilt")                    => JsSuccess(Spoilt)
      case JsString("RepackagedDraughtProducts") => JsSuccess(RepackagedDraughtProducts)
      case JsString("Drawback")                  => JsSuccess(Drawback)
      case _                                     => JsError("Invalid Adjustment Type")
    }

    def writes(adjustmentType: AdjustmentType): JsValue = JsString(adjustmentType.toString)
  }
}
