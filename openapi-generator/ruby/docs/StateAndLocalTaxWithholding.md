# OpenapiClient::StateAndLocalTaxWithholding

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **state_code** | [**StateCode**](StateCode.md) |  | [optional] |
| **state** | [**StateTaxWithholding**](StateTaxWithholding.md) |  | [optional] |
| **local** | [**LocalTaxWithholding**](LocalTaxWithholding.md) |  | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::StateAndLocalTaxWithholding.new(
  state_code: null,
  state: null,
  local: null
)
```

