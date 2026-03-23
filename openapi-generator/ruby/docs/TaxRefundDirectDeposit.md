# OpenapiClient::TaxRefundDirectDeposit

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **institution_name** | **String** | Name of institution | [optional] |
| **rtn** | **String** | Routing transit number | [optional] |
| **account_number** | **String** | Account number | [optional] |
| **account_nick_name** | **String** | Account nickname | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::TaxRefundDirectDeposit.new(
  institution_name: null,
  rtn: null,
  account_number: null,
  account_nick_name: null
)
```

