# OpenapiClient::HealthInsuranceCoveredIndividual

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **name** | [**IndividualName**](IndividualName.md) |  | [optional] |
| **tin** | **String** | Social security number or other TIN | [optional] |
| **date_of_birth** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |
| **covered_all12_months** | **Boolean** | Covered all 12 months | [optional] |
| **covered_months** | [**Array&lt;MonthAbbreviation&gt;**](MonthAbbreviation.md) | Months covered | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::HealthInsuranceCoveredIndividual.new(
  name: null,
  tin: null,
  date_of_birth: Wed Jul 14 18:00:00 MDT 2021,
  covered_all12_months: null,
  covered_months: null
)
```

