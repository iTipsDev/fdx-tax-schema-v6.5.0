# OpenapiClient::Tax1099Int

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
| **payer_rtn** | **String** | Payer&#39;s RTN | [optional] |
| **interest_income** | **Float** | Box 1, Interest income | [optional] |
| **early_withdrawal_penalty** | **Float** | Box 2, Early withdrawal penalty | [optional] |
| **us_bond_interest** | **Float** | Box 3, Interest on U.S. Savings Bonds and Treasury obligations | [optional] |
| **federal_tax_withheld** | **Float** | Box 4, Federal income tax withheld | [optional] |
| **investment_expenses** | **Float** | Box 5, Investment expenses | [optional] |
| **foreign_tax_paid** | **Float** | Box 6, Foreign tax paid | [optional] |
| **foreign_country** | **String** | Box 7, Foreign country or U.S. possession | [optional] |
| **tax_exempt_interest** | **Float** | Box 8, Tax-exempt interest | [optional] |
| **specified_pab_interest** | **Float** | Box 9, Specified private activity bond interest | [optional] |
| **market_discount** | **Float** | Box 10, Market discount | [optional] |
| **bond_premium** | **Float** | Box 11, Bond premium | [optional] |
| **us_bond_premium** | **Float** | Box 12, Bond premium on Treasury obligations | [optional] |
| **tax_exempt_bond_premium** | **Float** | Box 13, Bond premium on tax-exempt bond | [optional] |
| **cusip_number** | **String** | Box 14, Tax-exempt bond CUSIP no. | [optional] |
| **state_and_local** | [**Array&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 15-17, State and Local tax withholding | [optional] |
| **foreign_incomes** | [**Array&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Supplemental foreign income amount information (description is country) | [optional] |
| **state_tax_exempt_income** | [**Array&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Supplemental tax-exempt income by state (description is state) | [optional] |
| **second_tin_notice** | **Boolean** | Second TIN Notice | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::Tax1099Int.new(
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
  payer_rtn: null,
  interest_income: null,
  early_withdrawal_penalty: null,
  us_bond_interest: null,
  federal_tax_withheld: null,
  investment_expenses: null,
  foreign_tax_paid: null,
  foreign_country: null,
  tax_exempt_interest: null,
  specified_pab_interest: null,
  market_discount: null,
  bond_premium: null,
  us_bond_premium: null,
  tax_exempt_bond_premium: null,
  cusip_number: null,
  state_and_local: null,
  foreign_incomes: null,
  state_tax_exempt_income: null,
  second_tin_notice: null
)
```

