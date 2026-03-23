# OpenapiClient::K1Supplemental

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **foreign_partnership** | **Boolean** | Foreign partnership | [optional] |
| **farm_activity** | **Boolean** | Self-employment is from a farm activity, for Form 1065 Schedule K-1 Box 14 with code A | [optional] |
| **other_income** | [**K1OtherIncome**](K1OtherIncome.md) |  | [optional] |
| **other_deductions** | [**K1OtherDeductions**](K1OtherDeductions.md) |  | [optional] |
| **alternative_minimum_tax** | [**K1AlternativeMinimumTax**](K1AlternativeMinimumTax.md) |  | [optional] |
| **interest_income** | [**K1InterestIncome**](K1InterestIncome.md) |  | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::K1Supplemental.new(
  foreign_partnership: null,
  farm_activity: null,
  other_income: null,
  other_deductions: null,
  alternative_minimum_tax: null,
  interest_income: null
)
```

