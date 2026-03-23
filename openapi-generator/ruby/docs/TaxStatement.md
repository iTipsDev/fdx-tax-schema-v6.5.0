# OpenapiClient::TaxStatement

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **tax_year** | **Integer** | The four-digit year for which a tax form applies. FDX Tax data API was completed with v3.0 in fall of 2018 | [optional] |
| **tax_statement_id** | **String** | Value for a unique identifier | [optional] |
| **issuer** | [**TaxParty**](TaxParty.md) |  | [optional] |
| **recipient** | [**TaxParty**](TaxParty.md) |  | [optional] |
| **tax_data_type** | [**TaxDataType**](TaxDataType.md) |  | [optional] |
| **forms** | [**Array&lt;TaxData&gt;**](TaxData.md) | The list of data contents for all included tax forms, response should include one of &#x60;forms&#x60; or &#x60;pdf&#x60; | [optional] |
| **pdf** | **String** | PDF version of the tax statement containing all form pages, binary encoded as Base64, response should include one of &#x60;pdf&#x60; or &#x60;forms&#x60; | [optional] |
| **attributes** | [**Array&lt;FiAttribute&gt;**](FiAttribute.md) | Additional tax statement attributes that the provider wishes to include | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::TaxStatement.new(
  tax_year: 2023,
  tax_statement_id: null,
  issuer: null,
  recipient: null,
  tax_data_type: null,
  forms: null,
  pdf: null,
  attributes: null
)
```

