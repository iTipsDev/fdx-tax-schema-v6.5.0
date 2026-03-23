# OpenapiClient::Tax1099Ltc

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
| **ltc_benefits** | **Float** | Box 1, Gross long-term care benefits paid | [optional] |
| **death_benefits** | **Float** | Box 2, Accelerated death benefits paid | [optional] |
| **per_diem** | **Boolean** | Box 3, Per diem | [optional] |
| **reimbursed_amount** | **Boolean** | Box 3, Reimbursed amount | [optional] |
| **insured_id** | **String** | INSURED&#39;S taxpayer identification no. | [optional] |
| **insured_name_address** | [**NameAddress**](NameAddress.md) |  | [optional] |
| **qualified_contract** | **Boolean** | Box 4, Qualified contract | [optional] |
| **chronically_ill** | **Boolean** | Box 5, Chronically ill | [optional] |
| **terminally_ill** | **Boolean** | Box 5, Terminally ill | [optional] |
| **date_certified** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::Tax1099Ltc.new(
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
  ltc_benefits: null,
  death_benefits: null,
  per_diem: null,
  reimbursed_amount: null,
  insured_id: null,
  insured_name_address: null,
  qualified_contract: null,
  chronically_ill: null,
  terminally_ill: null,
  date_certified: Wed Jul 14 18:00:00 MDT 2021
)
```

