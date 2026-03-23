# OpenapiClient::Tax1099Patr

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
| **patronage_dividends** | **Float** | Box 1, Patronage dividends | [optional] |
| **nonpatronage_distributions** | **Float** | Box 2, Nonpatronage distributions | [optional] |
| **per_unit_retain_allocations** | **Float** | Box 3, Per-unit retain allocations | [optional] |
| **federal_tax_withheld** | **Float** | Box 4, Federal income tax withheld | [optional] |
| **redemption** | **Float** | Box 5, Redemption of nonqualified notices and retain allocations | [optional] |
| **section199_deduction** | **Float** | Box 6, Section 199A(g) deduction | [optional] |
| **qualified_payments** | **Float** | Box 7, Qualified payments | [optional] |
| **section199_qualified_items** | **Float** | Box 8, Section 199A(a) qualified items | [optional] |
| **section199_sstb_items** | **Float** | Box 9, Section 199A(a) SSTB (Specified Service Trade or Business) items | [optional] |
| **investment_credit** | **Float** | Box 10, Investment credit | [optional] |
| **work_opportunity_credit** | **Float** | Box 11, Work opportunity credit | [optional] |
| **other_credits_and_deductions** | **Float** | Box 12, Other credits and deductions | [optional] |
| **specified_coop** | **Boolean** | Box 13, Specified Cooperative | [optional] |
| **state_and_local** | [**StateAndLocalTaxWithholding**](StateAndLocalTaxWithholding.md) |  | [optional] |
| **second_tin_notice** | **Boolean** | Second TIN Notice | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::Tax1099Patr.new(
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
  patronage_dividends: null,
  nonpatronage_distributions: null,
  per_unit_retain_allocations: null,
  federal_tax_withheld: null,
  redemption: null,
  section199_deduction: null,
  qualified_payments: null,
  section199_qualified_items: null,
  section199_sstb_items: null,
  investment_credit: null,
  work_opportunity_credit: null,
  other_credits_and_deductions: null,
  specified_coop: null,
  state_and_local: null,
  second_tin_notice: null
)
```

