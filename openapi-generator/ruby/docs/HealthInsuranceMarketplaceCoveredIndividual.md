# OpenapiClient::HealthInsuranceMarketplaceCoveredIndividual

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **name** | **String** | Covered individual name | [optional] |
| **tin** | **String** | Covered individual SSN | [optional] |
| **date_of_birth** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |
| **policy_start_date** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |
| **policy_termination_date** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::HealthInsuranceMarketplaceCoveredIndividual.new(
  name: null,
  tin: null,
  date_of_birth: Wed Jul 14 18:00:00 MDT 2021,
  policy_start_date: Wed Jul 14 18:00:00 MDT 2021,
  policy_termination_date: Wed Jul 14 18:00:00 MDT 2021
)
```

