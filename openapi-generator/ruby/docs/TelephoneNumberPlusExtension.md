# OpenapiClient::TelephoneNumberPlusExtension

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **type** | [**TelephoneNumberPurpose**](TelephoneNumberPurpose.md) |  | [optional] |
| **country** | **String** | Country calling codes defined by ITU-T recommendations E.123 and E.164, such as &#39;+1&#39; for United States and Canada, see [List_of_country_calling_codes](https://en.wikipedia.org/wiki/List_of_country_calling_codes) | [optional] |
| **number** | **String** | Telephone subscriber number defined by ITU-T recommendation E.164 | [optional] |
| **network** | [**TelephoneNetwork**](TelephoneNetwork.md) |  | [optional] |
| **primary** | **Boolean** | Whether this is the primary and first telephone number to call | [optional] |
| **extension** | **String** | An arbitrary length telephone number extension | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::TelephoneNumberPlusExtension.new(
  type: null,
  country: null,
  number: null,
  network: null,
  primary: null,
  extension: null
)
```

