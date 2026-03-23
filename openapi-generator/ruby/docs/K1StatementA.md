# OpenapiClient::K1StatementA

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **qbi_items** | [**Array&lt;K1StatementAQbiItems&gt;**](K1StatementAQbiItems.md) | Qualified Business Income (QBI) or qualified Publicly Traded Partnership (PTP) items subject to partner-specific determinations | [optional] |
| **reit_dividends** | **Float** | Qualified Real Estate Investment Trust (REIT) dividends | [optional] |
| **self_employed_health_insurance** | **Float** | Self-employed health insurance deduction allocable to Qualified Business Income (QBI) | [optional] |
| **self_employed_retirement** | **Float** | Self-employed retirement deduction allocable to Qualified Business Income (QBI) | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::K1StatementA.new(
  qbi_items: null,
  reit_dividends: null,
  self_employed_health_insurance: null,
  self_employed_retirement: null
)
```

