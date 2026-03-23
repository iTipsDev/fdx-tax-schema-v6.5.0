# OpenapiClient::TaxW2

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
| **control_number** | **String** | Box d, Control number | [optional] |
| **wages** | **Float** | Box 1, Wages, tips, other compensation | [optional] |
| **federal_tax_withheld** | **Float** | Box 2, Federal income tax withheld | [optional] |
| **social_security_wages** | **Float** | Box 3, Social security wages | [optional] |
| **social_security_tax_withheld** | **Float** | Box 4, Social security tax withheld | [optional] |
| **medicare_wages** | **Float** | Box 5, Medicare wages and tips | [optional] |
| **medicare_tax_withheld** | **Float** | Box 6, Medicare tax withheld | [optional] |
| **social_security_tips** | **Float** | Box 7, Social security tips | [optional] |
| **allocated_tips** | **Float** | Box 8, Allocated tips | [optional] |
| **dependent_care_benefit** | **Float** | Box 10, Dependent care benefits | [optional] |
| **non_qualified_plan** | **Float** | Box 11, Nonqualified plans | [optional] |
| **codes** | [**Array&lt;CodeAmount&gt;**](CodeAmount.md) | Box 12, Codes and amounts | [optional] |
| **statutory** | **Boolean** | Box 13, Statutory employee | [optional] |
| **retirement_plan** | **Boolean** | Box 13, Retirement plan | [optional] |
| **third_party_sick_pay** | **Boolean** | Box 13, Third-party sick pay | [optional] |
| **espp_qualified** | **Float** | Employee Stock Purchase Plan Qualified Disposition amount | [optional] |
| **espp_non_qualified** | **Float** | Employee Stock Purchase Plan Nonqualified Disposition amount | [optional] |
| **other** | [**Array&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 14, Other descriptions and amounts | [optional] |
| **state_and_local** | [**Array&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 15-20, State and Local tax withholding | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::TaxW2.new(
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
  control_number: null,
  wages: null,
  federal_tax_withheld: null,
  social_security_wages: null,
  social_security_tax_withheld: null,
  medicare_wages: null,
  medicare_tax_withheld: null,
  social_security_tips: null,
  allocated_tips: null,
  dependent_care_benefit: null,
  non_qualified_plan: null,
  codes: null,
  statutory: null,
  retirement_plan: null,
  third_party_sick_pay: null,
  espp_qualified: null,
  espp_non_qualified: null,
  other: null,
  state_and_local: null
)
```

