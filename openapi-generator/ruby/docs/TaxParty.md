# OpenapiClient::TaxParty

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **tin** | **String** | Issuer or recipient Tax Identification Number. The issuer TIN should normally not be truncated or masked. The recipient TIN may be truncated or masked on this recipient copy (though the full TIN will be filed on IRS copy). Usually EIN for issuer and SSN for recipient | [optional] |
| **party_type** | [**TaxPartyType**](TaxPartyType.md) |  | [optional] |
| **individual_name** | [**IndividualName**](IndividualName.md) |  | [optional] |
| **business_name** | [**BusinessName**](BusinessName.md) |  | [optional] |
| **address** | [**Address**](Address.md) |  | [optional] |
| **phone** | [**TelephoneNumberPlusExtension**](TelephoneNumberPlusExtension.md) |  | [optional] |
| **email** | **String** | Issuer or recipient email address. (Additional information, not part of IRS forms) | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::TaxParty.new(
  tin: null,
  party_type: null,
  individual_name: null,
  business_name: null,
  address: null,
  phone: null,
  email: null
)
```

