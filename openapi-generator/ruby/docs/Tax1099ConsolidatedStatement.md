# OpenapiClient::Tax1099ConsolidatedStatement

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
| **margin_interest_paid** | **Float** | Interest paid on margin account | [optional] |
| **payment_in_lieu_paid** | **Float** | Payment in lieu of dividends paid | [optional] |
| **advisor_fees_paid** | **Float** | Advisor fees paid | [optional] |
| **other_fees_paid** | **Float** | Other fees paid | [optional] |
| **corporate_bond_interest_paid** | **Float** | Accrued Interest Paid offset to form 1099-INT box 1, Corporate bond interest income | [optional] |
| **us_bond_interest_paid** | **Float** | Accrued Interest Paid offset to form 1099-INT box 3, accrued U.S. Treasury Notes and Bonds interest income | [optional] |
| **tax_exempt_interest_paid** | **Float** | Accrued Interest Paid offset to form 1099-INT box 8, tax exempt interest income from municipal bonds | [optional] |
| **specified_pab_interest_paid** | **Float** | Accrued Interest Paid offset to form 1099-INT box 9, tax exempt interest income from Private Activity Bonds | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::Tax1099ConsolidatedStatement.new(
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
  margin_interest_paid: null,
  payment_in_lieu_paid: null,
  advisor_fees_paid: null,
  other_fees_paid: null,
  corporate_bond_interest_paid: null,
  us_bond_interest_paid: null,
  tax_exempt_interest_paid: null,
  specified_pab_interest_paid: null
)
```

