# OpenapiClient::Error

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **code** | **String** | Error code defined by FDX API Specification or Data Provider indicating the error situation which has occurred | [optional] |
| **message** | **String** | End user displayable information which might help the customer diagnose an error | [optional] |
| **debug_message** | **String** | Message used to debug the root cause of the error. Contents should not be used in consumer&#39;s business logic. Can change at any time and should only be used for consumer to communicate with the data provider about an issue. Provider can include an error GUID in message for their use. | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::Error.new(
  code: null,
  message: null,
  debug_message: null
)
```

