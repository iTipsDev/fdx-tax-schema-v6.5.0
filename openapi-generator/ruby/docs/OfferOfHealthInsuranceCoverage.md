# OpenapiClient::OfferOfHealthInsuranceCoverage

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **coverage_code** | **String** | Offer of Coverage (enter required code) | [optional] |
| **required_contribution** | **Float** | Employee required contribution | [optional] |
| **section4980_h_code** | **String** | Section 4980H Safe Harbor and Other Relief (enter code) | [optional] |
| **postal_code** | **String** | Box 17, ZIP Code | [optional] |
| **month** | [**CoverageMonth**](CoverageMonth.md) |  | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::OfferOfHealthInsuranceCoverage.new(
  coverage_code: null,
  required_contribution: null,
  section4980_h_code: null,
  postal_code: null,
  month: null
)
```

