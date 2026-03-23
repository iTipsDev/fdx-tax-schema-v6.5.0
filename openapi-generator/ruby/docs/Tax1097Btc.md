# OpenapiClient::Tax1097Btc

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
| **filing_for_credit** | **Boolean** | Form 1097-BTC issuer is: Issuer of bond or its agent filing current year Form 1097-BTC for credit being reported | [optional] |
| **as_nominee** | **Boolean** | Form 1097-BTC issuer is: An entity or a person that received or should have received a current year Form 1097-BTC and is distributing part or all of that credit to others | [optional] |
| **total** | **Float** | Box 1, Total | [optional] |
| **bond_code** | **String** | Box 2a, Code | [optional] |
| **unique_id** | **String** | Box 2b, Unique Identifier | [optional] |
| **bond_type** | **String** | Box 3, Bond type | [optional] |
| **amounts** | [**Array&lt;MonthAmount&gt;**](MonthAmount.md) | Box 5, Amounts by month | [optional] |
| **comments** | **String** | Box 6, Comments | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::Tax1097Btc.new(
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
  filing_for_credit: null,
  as_nominee: null,
  total: null,
  bond_code: null,
  unique_id: null,
  bond_type: null,
  amounts: null,
  comments: null
)
```

