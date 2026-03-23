# OpenapiClient::Tax1099Misc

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
| **rents** | **Float** | Box 1, Rents | [optional] |
| **royalties** | **Float** | Box 2, Royalties | [optional] |
| **other_income** | **Float** | Box 3, Other income | [optional] |
| **federal_tax_withheld** | **Float** | Box 4, Federal income tax withheld | [optional] |
| **fishing_boat_proceeds** | **Float** | Box 5, Fishing boat proceeds | [optional] |
| **medical_health_payment** | **Float** | Box 6, Medical and health care payments | [optional] |
| **payer_direct_sales** | **Boolean** | Box 7, Payer made direct sales of $5,000 or more of consumer products to a buyer (recipient) for resale | [optional] |
| **substitute_payments** | **Float** | Box 8, Substitute payments in lieu of dividends or interest | [optional] |
| **crop_insurance** | **Float** | Box 9, Crop insurance proceeds | [optional] |
| **second_tin_notice** | **Boolean** | Second TIN Notice | [optional] |
| **gross_attorney** | **Float** | Box 10, Gross proceeds paid to an attorney | [optional] |
| **fish_purchased** | **Float** | Box 11, Fish purchased for resale | [optional] |
| **section409_a_deferrals** | **Float** | Box 12, Section 409A deferrals | [optional] |
| **foreign_account_tax_compliance** | **Boolean** | Box 13, FATCA filing requirement | [optional] |
| **excess_golden** | **Float** | Box 14, Excess golden parachute payments. Moved to 1099-NEC Box 3 for tax year 2025 | [optional] |
| **non_qualified_deferred_compensation** | **Float** | Box 15, Nonqualified Deferred Compensation | [optional] |
| **state_and_local** | [**Array&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 16-18, State and Local tax withholding | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::Tax1099Misc.new(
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
  rents: null,
  royalties: null,
  other_income: null,
  federal_tax_withheld: null,
  fishing_boat_proceeds: null,
  medical_health_payment: null,
  payer_direct_sales: null,
  substitute_payments: null,
  crop_insurance: null,
  second_tin_notice: null,
  gross_attorney: null,
  fish_purchased: null,
  section409_a_deferrals: null,
  foreign_account_tax_compliance: null,
  excess_golden: null,
  non_qualified_deferred_compensation: null,
  state_and_local: null
)
```

