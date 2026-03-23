# OpenapiClient::StateTaxWithholding

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **tax_withheld** | **Float** | Amount of state income tax withheld | [optional] |
| **tax_id** | **String** | Filer&#39;s state tax id | [optional] |
| **income** | **Float** | Income amount for state tax purposes | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::StateTaxWithholding.new(
  tax_withheld: null,
  tax_id: null,
  income: null
)
```

