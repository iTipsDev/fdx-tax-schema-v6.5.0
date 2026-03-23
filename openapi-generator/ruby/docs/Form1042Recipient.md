# OpenapiClient::Form1042Recipient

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
| **ch3_status_code** | **String** | Ch. 3 status code,   * Box 12b, Withholding Agent,   * Box 13f, Recipient,   * Box 15b, Intermediary or flow-through entity,   * Box 16d, Payer | [optional] |
| **ch4_status_code** | **String** | Ch. 4 status code,   * Box 12c, Withholding Agent,   * Box 13g, Recipient,   * Box 15c, Intermediary or flow-through entity,   * Box 16e, Payer | [optional] |
| **giin** | **String** | Agent&#39;s Global Intermediary Identification Number (GIIN),   * Box 12e, Withholding Agent,   * Box 13h, Recipient,   * Box 15e, Intermediary or flow-through entity,   * Box 16c, Payer | [optional] |
| **foreign_tin** | **String** | Foreign tax identification number, if any,   * Box 12g, Withholding Agent,   * Box 13i, Recipient,   * Box 15g, Intermediary or flow-through entity | [optional] |
| **lob_code** | **String** | Box 13j, Recipient&#39;s LOB code, if any | [optional] |
| **date_of_birth** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::Form1042Recipient.new(
  tin: null,
  party_type: null,
  individual_name: null,
  business_name: null,
  address: null,
  phone: null,
  email: null,
  ch3_status_code: null,
  ch4_status_code: null,
  giin: null,
  foreign_tin: null,
  lob_code: null,
  date_of_birth: Wed Jul 14 18:00:00 MDT 2021
)
```

