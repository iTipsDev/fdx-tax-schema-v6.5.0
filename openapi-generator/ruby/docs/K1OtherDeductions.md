# OpenapiClient::K1OtherDeductions

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **taxes** | **Float** | Other taxes included in 1065 K-1 box 13 or 1120-S K-1 box 12 | [optional] |
| **miscellaneous** | **Float** | Other miscellaneous deductions included in 1065 K-1 box 13 or 1120-S K-1 box 12 | [optional] |
| **retirement_plan_payments** | **Float** | Retirement plan payments included in 1065 K-1 box 13 or 1120-S K-1 box 12 | [optional] |
| **plan_type** | [**RetirementPlanType**](RetirementPlanType.md) |  | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::K1OtherDeductions.new(
  taxes: null,
  miscellaneous: null,
  retirement_plan_payments: null,
  plan_type: null
)
```

