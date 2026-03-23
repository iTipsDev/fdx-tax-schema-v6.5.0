# OpenapiClient::Tax1099Div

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
| **ordinary_dividends** | **Float** | Box 1a, Total ordinary dividends | [optional] |
| **qualified_dividends** | **Float** | Box 1b, Qualified dividends | [optional] |
| **total_capital_gain** | **Float** | Box 2a, Total capital gain distributions | [optional] |
| **unrecaptured1250_gain** | **Float** | Box 2b, Unrecaptured Section 1250 gain | [optional] |
| **section1202_gain** | **Float** | Box 2c, Section 1202 gain | [optional] |
| **collectibles_gain** | **Float** | Box 2d, Collectibles (28%) gain | [optional] |
| **section897_dividends** | **Float** | Box 2e, Section 897 ordinary dividends | [optional] |
| **section897_capital_gain** | **Float** | Box 2f, Section 897 capital gain | [optional] |
| **non_taxable_distribution** | **Float** | Box 3, Nondividend distributions | [optional] |
| **federal_tax_withheld** | **Float** | Box 4, Federal income tax withheld | [optional] |
| **section199_a_dividends** | **Float** | Box 5, Section 199A dividends | [optional] |
| **investment_expenses** | **Float** | Box 6, Investment expenses | [optional] |
| **foreign_tax_paid** | **Float** | Box 7, Foreign tax paid | [optional] |
| **foreign_country** | **String** | Box 8, Foreign country or U.S. possession | [optional] |
| **cash_liquidation** | **Float** | Box 9, Cash liquidation distributions | [optional] |
| **non_cash_liquidation** | **Float** | Box 10, Noncash liquidation distributions | [optional] |
| **foreign_account_tax_compliance** | **Boolean** | Box 11, FATCA filing requirement | [optional] |
| **tax_exempt_interest_dividend** | **Float** | Box 12, Exempt-interest dividends | [optional] |
| **specified_pab_interest_dividend** | **Float** | Box 13, Specified private activity bond interest dividends | [optional] |
| **state_and_local** | [**Array&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 14-16, State and Local tax withholding | [optional] |
| **foreign_incomes** | [**Array&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Foreign income information | [optional] |
| **state_tax_exempt_incomes** | [**Array&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Tax exempt income state information | [optional] |
| **second_tin_notice** | **Boolean** | Second TIN Notice | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::Tax1099Div.new(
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
  ordinary_dividends: null,
  qualified_dividends: null,
  total_capital_gain: null,
  unrecaptured1250_gain: null,
  section1202_gain: null,
  collectibles_gain: null,
  section897_dividends: null,
  section897_capital_gain: null,
  non_taxable_distribution: null,
  federal_tax_withheld: null,
  section199_a_dividends: null,
  investment_expenses: null,
  foreign_tax_paid: null,
  foreign_country: null,
  cash_liquidation: null,
  non_cash_liquidation: null,
  foreign_account_tax_compliance: null,
  tax_exempt_interest_dividend: null,
  specified_pab_interest_dividend: null,
  state_and_local: null,
  foreign_incomes: null,
  state_tax_exempt_incomes: null,
  second_tin_notice: null
)
```

