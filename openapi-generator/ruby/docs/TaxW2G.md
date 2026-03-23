# OpenapiClient::TaxW2G

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **tax_year** | **Integer** | The four-digit year for which a tax form applies. FDX Tax data API was completed with v3.0 in fall of 2018 | [optional] |
| **corrected** | **Boolean** | True to indicate this is a corrected tax form | [optional] |
| **account_id** | **String** | Value for a unique identifier | [optional] |
| **tax_form_id** | **String** | Value for a unique identifier | [optional] |
| **tax_form_date** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |
| **additional_information** | **String** | Additional explanation text or content about this tax form | [optional] |
| **tax_form_type** | [**TaxFormType**](TaxFormType.md) |  | [optional] |
| **issuer** | [**TaxParty**](TaxParty.md) |  | [optional] |
| **recipient** | [**TaxParty**](TaxParty.md) |  | [optional] |
| **attributes** | [**Array&lt;TaxFormAttribute&gt;**](TaxFormAttribute.md) | Additional attributes for this tax form when defined fields are not available. Some specific additional attributes already defined by providers: Fields required by [IRS FIRE](https://www.irs.gov/e-file-providers/filing-information-returns-electronically-fire): Name Control, Type of Identification Number (EIN, SSN, ITIN, ATIN). (ATIN is tax ID number for pending adoptions.) Tax form provider field for taxpayer notification: Recipient Email Address. | [optional] |
| **error** | [**Error**](Error.md) |  | [optional] |
| **links** | [**HateoasLinks**](HateoasLinks.md) |  | [optional] |
| **winnings** | **Float** | Box 1, Reportable winnings | [optional] |
| **date_won** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |
| **type_of_wager** | **String** | Box 3, Type of wager | [optional] |
| **federal_tax_withheld** | **Float** | Box 4, Federal income tax withheld | [optional] |
| **transaction** | **String** | Box 5, Transaction | [optional] |
| **race** | **String** | Box 6, Race | [optional] |
| **identical_winnings** | **Float** | Box 7, Winnings from identical wagers | [optional] |
| **cashier** | **String** | Box 8, Cashier | [optional] |
| **window** | **String** | Box 10, Window | [optional] |
| **first_id** | **String** | Box 11, First I.D. | [optional] |
| **second_id** | **String** | Box 12, Second I.D. | [optional] |
| **state_and_local** | [**Array&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 13-18, State and Local tax withholding, use income fields for state (box 14) and local (box 16) winnings amounts | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::TaxW2G.new(
  tax_year: 2023,
  corrected: null,
  account_id: null,
  tax_form_id: null,
  tax_form_date: Wed Jul 14 18:00:00 MDT 2021,
  additional_information: null,
  tax_form_type: null,
  issuer: null,
  recipient: null,
  attributes: [{name&#x3D;nameControl, value&#x3D;WILC}, {name&#x3D;recipientIdType, value&#x3D;EIN, code&#x3D;1}, {name&#x3D;recipientIdType, value&#x3D;SSN, code&#x3D;2}, {name&#x3D;recipientIdType, value&#x3D;ITIN, code&#x3D;2}, {name&#x3D;recipientIdType, value&#x3D;ATIN, code&#x3D;2}],
  error: null,
  links: null,
  winnings: null,
  date_won: Wed Jul 14 18:00:00 MDT 2021,
  type_of_wager: null,
  federal_tax_withheld: null,
  transaction: null,
  race: null,
  identical_winnings: null,
  cashier: null,
  window: null,
  first_id: null,
  second_id: null,
  state_and_local: null
)
```

