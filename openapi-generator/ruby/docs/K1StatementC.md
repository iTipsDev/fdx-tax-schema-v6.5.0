# OpenapiClient::K1StatementC

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **qbi_items** | [**Array&lt;K1StatementCQbiItems&gt;**](K1StatementCQbiItems.md) | Qualified Business Income (QBI) items allocable to qualified payments subject to partner-specific determinations | [optional] |
| **section199_ag_deduction** | **Float** | Section 199A(g) deduction | [optional] |
| **self_employed_health_insurance** | **Float** | Self-employed health insurance deduction allocable to Qualified Business Income (QBI) | [optional] |
| **self_employed_retirement** | **Float** | Self-employed retirement deduction allocable to Qualified Business Income (QBI) | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::K1StatementC.new(
  qbi_items: null,
  section199_ag_deduction: null,
  self_employed_health_insurance: null,
  self_employed_retirement: null
)
```

