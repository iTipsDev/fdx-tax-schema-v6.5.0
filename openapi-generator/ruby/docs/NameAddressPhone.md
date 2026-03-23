# OpenapiClient::NameAddressPhone

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **line1** | **String** | String of maximum length 64 | [optional] |
| **line2** | **String** | String of maximum length 64 | [optional] |
| **line3** | **String** | String of maximum length 64 | [optional] |
| **city** | **String** | String of maximum length 64 | [optional] |
| **region** | **String** | String of maximum length 64 | [optional] |
| **postal_code** | **String** | Postal code | [optional] |
| **country** | [**Iso3166CountryCode**](Iso3166CountryCode.md) |  | [optional] |
| **name1** | **String** | Name line 1 | [optional] |
| **name2** | **String** | Name line 2 | [optional] |
| **phone** | [**TelephoneNumberPlusExtension**](TelephoneNumberPlusExtension.md) |  | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::NameAddressPhone.new(
  line1: null,
  line2: null,
  line3: null,
  city: null,
  region: null,
  postal_code: null,
  country: null,
  name1: null,
  name2: null,
  phone: null
)
```

