# OpenapiClient::K1InterestIncome

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **us_treasury_interest** | **Float** | Portion of interest income from US Treasury obligations | [optional] |
| **us_treasury_dividend** | **Float** | Portion of dividend income from US Treasury obligations | [optional] |
| **tax_exempt_state_interest** | **Float** | Portion of municipal bond interest income which is tax exempt from taxpayer&#39;s State | [optional] |
| **private_activity_bond_interest** | **Float** | Private activity bond interest | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::K1InterestIncome.new(
  us_treasury_interest: null,
  us_treasury_dividend: null,
  tax_exempt_state_interest: null,
  private_activity_bond_interest: null
)
```

