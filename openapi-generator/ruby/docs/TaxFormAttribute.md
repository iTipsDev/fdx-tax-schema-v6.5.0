# OpenapiClient::TaxFormAttribute

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **name** | **String** | Name of attribute | [optional] |
| **value** | **String** | Value of attribute | [optional] |
| **box_number** | **String** | Box number on a tax form, if any | [optional] |
| **code** | **String** | Tax form code for the given box number, if any | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::TaxFormAttribute.new(
  name: null,
  value: null,
  box_number: null,
  code: null
)
```

