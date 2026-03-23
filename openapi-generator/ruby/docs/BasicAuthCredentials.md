# OpenapiClient::BasicAuthCredentials

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **tax_year** | **Integer** | The four-digit year for which a tax form applies. FDX Tax data API was completed with v3.0 in fall of 2018 | [optional] |
| **tax_form_type** | [**TaxFormType**](TaxFormType.md) |  | [optional] |
| **id** | **String** | Value for a unique identifier | [optional] |
| **passcode** | **String** | Value for a unique identifier | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::BasicAuthCredentials.new(
  tax_year: 2023,
  tax_form_type: null,
  id: null,
  passcode: null
)
```

