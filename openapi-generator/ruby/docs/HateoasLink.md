# OpenapiClient::HateoasLink

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **href** | **String** | URL to invoke the action on the resource |  |
| **action** | [**HttpAction**](HttpAction.md) |  | [optional] |
| **rel** | **String** | Relation of this link to its containing entity, as defined by and with many example relation values at [IETF RFC5988](https://datatracker.ietf.org/doc/html/rfc5988) | [optional] |
| **types** | [**Array&lt;ContentTypes&gt;**](ContentTypes.md) | Content-types that can be used in the Accept header | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::HateoasLink.new(
  href: https://api.fi.com/fdx/v4/accounts/12345,
  action: null,
  rel: null,
  types: null
)
```

