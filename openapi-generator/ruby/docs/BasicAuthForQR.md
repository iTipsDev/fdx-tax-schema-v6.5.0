# OpenapiClient::BasicAuthForQR

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **basic_auth** | [**BasicAuthCredentials**](BasicAuthCredentials.md) |  | [optional] |
| **version** | [**FdxVersion**](FdxVersion.md) |  | [optional] |
| **software_id** | **String** | The FDX registration ID of company or software generating this tax data | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::BasicAuthForQR.new(
  basic_auth: null,
  version: null,
  software_id: null
)
```

