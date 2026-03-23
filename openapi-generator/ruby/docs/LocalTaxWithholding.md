# OpenapiClient::LocalTaxWithholding

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **tax_withheld** | **Float** | Amount of local income tax withheld | [optional] |
| **locality_name** | **String** | Locality name | [optional] |
| **income** | **Float** | Income amount for local tax purposes | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::LocalTaxWithholding.new(
  tax_withheld: null,
  locality_name: null,
  income: null
)
```

