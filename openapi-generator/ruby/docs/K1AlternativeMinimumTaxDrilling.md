# OpenapiClient::K1AlternativeMinimumTaxDrilling

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **gross_income** | **Float** | Oil and gas or Geothermal gross income included in 1065 K-1 box 17 or 1120-S K-1 box 15 | [optional] |
| **deductions** | **Float** | Oil and gas or Geothermal deductions included in 1065 K-1 box 17 or 1120-S K-1 box 15 | [optional] |
| **excess_idc** | **Float** | Oil and gas or Geothermal excess Intangible Drilling Costs (IDC) included in 1065 K-1 box 17 or 1120-S K-1 box 15 | [optional] |
| **excess_depletion** | **Float** | Oil and gas excess depletion included in 1065 K-1 box 17 or 1120-S K-1 box 15 | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::K1AlternativeMinimumTaxDrilling.new(
  gross_income: null,
  deductions: null,
  excess_idc: null,
  excess_depletion: null
)
```

