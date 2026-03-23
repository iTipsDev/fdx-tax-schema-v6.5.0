# OpenapiClient::RoyaltyIncomeStatement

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
| **property_address** | [**Address**](Address.md) |  | [optional] |
| **royalties** | **Float** | Box 3, Royalties received | [optional] |
| **advertising** | **Float** | Box 5, Advertising | [optional] |
| **auto** | **Float** | Box 6, Auto and travel | [optional] |
| **cleaning** | **Float** | Box 7, Cleaning and maintenance | [optional] |
| **commissions** | **Float** | Box 8, Commissions | [optional] |
| **insurance** | **Float** | Box 9, Insurance | [optional] |
| **legal** | **Float** | Box 10, Legal and other professional fees | [optional] |
| **management_fees** | **Float** | Box 11, Management fees | [optional] |
| **mortgage_interest** | **Float** | Box 12, Mortgage interest paid to banks, etc. | [optional] |
| **other_interest** | **Float** | Box 13, Other interest | [optional] |
| **repairs** | **Float** | Box 14, Repairs | [optional] |
| **supplies** | **Float** | Box 15, Supplies | [optional] |
| **taxes** | **Float** | Box 16, Taxes | [optional] |
| **utilities** | **Float** | Box 17, Utilities | [optional] |
| **depletion_expense** | **Float** | Box 18, Depletion | [optional] |
| **other_expenses** | [**Array&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 19, Other expenses | [optional] |
| **capital_expenditures** | [**Array&lt;DateAmount&gt;**](DateAmount.md) | Capital expenditures, for use in calculating Depreciation | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::RoyaltyIncomeStatement.new(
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
  property_address: null,
  royalties: null,
  advertising: null,
  auto: null,
  cleaning: null,
  commissions: null,
  insurance: null,
  legal: null,
  management_fees: null,
  mortgage_interest: null,
  other_interest: null,
  repairs: null,
  supplies: null,
  taxes: null,
  utilities: null,
  depletion_expense: null,
  other_expenses: null,
  capital_expenditures: null
)
```

