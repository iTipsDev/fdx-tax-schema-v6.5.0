# OpenapiClient::K1QbiPartnerSpecificItems

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **business_description** | **String** | Business description | [optional] |
| **publicly_traded_partnership** | **Boolean** | Publicly Traded Partnership (PTP) checkbox | [optional] |
| **aggregated** | **Boolean** | Aggregated checkbox | [optional] |
| **specified_service_business** | **Boolean** | Specified Service Trade or Business (SSTB) checkbox | [optional] |
| **ordinary_income** | **Float** | Ordinary business income (loss) | [optional] |
| **rental_income** | **Float** | Rental income (loss) | [optional] |
| **royalty_income** | **Float** | Royalty income (loss) | [optional] |
| **section1231_gain** | **Float** | Section 1231 gain (loss) | [optional] |
| **other_income** | **Float** | Other income (loss) | [optional] |
| **section179_deduction** | **Float** | Section 179 deduction | [optional] |
| **other_deductions** | **Float** | Other deductions | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::K1QbiPartnerSpecificItems.new(
  business_description: null,
  publicly_traded_partnership: null,
  aggregated: null,
  specified_service_business: null,
  ordinary_income: null,
  rental_income: null,
  royalty_income: null,
  section1231_gain: null,
  other_income: null,
  section179_deduction: null,
  other_deductions: null
)
```

