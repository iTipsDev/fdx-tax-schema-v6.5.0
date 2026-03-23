# OpenapiClient::HealthInsuranceCoverage

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **enrollment_premium** | **Float** | Monthly enrollment premiums | [optional] |
| **slcsp_premium** | **Float** | Monthly second lowest cost silver plan (SLCSP) premium | [optional] |
| **advance_premium_tax_credit_payment** | **Float** | Monthly advance payment of premium tax credit | [optional] |
| **month** | [**CoverageMonth**](CoverageMonth.md) |  | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::HealthInsuranceCoverage.new(
  enrollment_premium: null,
  slcsp_premium: null,
  advance_premium_tax_credit_payment: null,
  month: null
)
```

