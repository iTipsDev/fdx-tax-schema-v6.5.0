# OpenapiClient::K1AlternativeMinimumTax

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **leased_property_depreciation** | **Float** | Leased personal property - accelerated depreciation pre-1987 amounts included in 1065 K-1 box 17 or 1120-S K-1 box 15 | [optional] |
| **real_property_depreciation** | **Float** | Real property - accelerated depreciation pre-1987 amounts included in 1065 K-1 box 17 or 1120-S K-1 box 15 | [optional] |
| **oil_and_gas** | [**K1AlternativeMinimumTaxDrilling**](K1AlternativeMinimumTaxDrilling.md) |  | [optional] |
| **geothermal** | [**K1AlternativeMinimumTaxDrilling**](K1AlternativeMinimumTaxDrilling.md) |  | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::K1AlternativeMinimumTax.new(
  leased_property_depreciation: null,
  real_property_depreciation: null,
  oil_and_gas: null,
  geothermal: null
)
```

