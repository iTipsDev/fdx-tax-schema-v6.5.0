# OpenapiClient::Tax1099Oid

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
| **foreign_account_tax_compliance** | **Boolean** | FATCA filing requirement | [optional] |
| **account_number** | **String** | Account number | [optional] |
| **original_issue_discount** | **Float** | Box 1, Original issue discount | [optional] |
| **other_periodic_interest** | **Float** | Box 2, Other periodic interest | [optional] |
| **early_withdrawal_penalty** | **Float** | Box 3, Early withdrawal penalty | [optional] |
| **federal_tax_withheld** | **Float** | Box 4, Federal income tax withheld | [optional] |
| **market_discount** | **Float** | Box 5, Market discount | [optional] |
| **acquisition_premium** | **Float** | Box 6, Acquisition premium | [optional] |
| **oid_description** | **String** | Box 7, Description | [optional] |
| **discount_on_treasury_obligations** | **Float** | Box 8, Original issue discount on U.S. Treasury obligations | [optional] |
| **investment_expenses** | **Float** | Box 9, Investment expenses | [optional] |
| **bond_premium** | **Float** | Box 10, Bond premium | [optional] |
| **tax_exempt_oid** | **Float** | Box 11, Tax-exempt OID | [optional] |
| **state_and_local** | [**Array&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 12-14, State and Local tax withheld | [optional] |
| **state_exempt_oid** | [**Array&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Supplemental: State name and tax-exempt OID by state | [optional] |
| **second_tin_notice** | **Boolean** | Second TIN Notice | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::Tax1099Oid.new(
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
  foreign_account_tax_compliance: null,
  account_number: null,
  original_issue_discount: null,
  other_periodic_interest: null,
  early_withdrawal_penalty: null,
  federal_tax_withheld: null,
  market_discount: null,
  acquisition_premium: null,
  oid_description: null,
  discount_on_treasury_obligations: null,
  investment_expenses: null,
  bond_premium: null,
  tax_exempt_oid: null,
  state_and_local: null,
  state_exempt_oid: null,
  second_tin_notice: null
)
```

