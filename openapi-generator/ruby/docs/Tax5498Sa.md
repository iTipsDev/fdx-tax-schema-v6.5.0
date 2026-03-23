# OpenapiClient::Tax5498Sa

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
| **account_number** | **String** | Account number | [optional] |
| **msa_contributions** | **Float** | Box 1, Employee or self-employed person&#39;s Archer MSA contributions made in current and following years for current year | [optional] |
| **total_contributions** | **Float** | Box 2, Total contributions made in current year | [optional] |
| **total_post_year_end** | **Float** | Box 3, Total HSA or Archer MSA contributions made in following year for current year | [optional] |
| **rollover_contributions** | **Float** | Box 4, Rollover contributions | [optional] |
| **fair_market_value** | **Float** | Box 5, Fair market value of HSA, Archer MSA, or Medicare Advantage (MA) MSA | [optional] |
| **hsa** | **Boolean** | Box 6a, HSA | [optional] |
| **archer** | **Boolean** | Box 6b, Archer MSA | [optional] |
| **ma_msa** | **Boolean** | Box 6c, Medicare Advantage (MA) MSA | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::Tax5498Sa.new(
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
  account_number: null,
  msa_contributions: null,
  total_contributions: null,
  total_post_year_end: null,
  rollover_contributions: null,
  fair_market_value: null,
  hsa: null,
  archer: null,
  ma_msa: null
)
```

