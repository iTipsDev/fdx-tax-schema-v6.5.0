# OpenapiClient::BusinessIncomeStatement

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
| **business_name** | **String** | Box C, Business name | [optional] |
| **sales** | **Float** | Box 1, Gross receipts or sales | [optional] |
| **returns** | **Float** | Box 2, Returns and allowances | [optional] |
| **other_income** | [**Array&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 6, Other income, including federal and state gasoline or fuel tax credit or refund | [optional] |
| **advertising** | **Float** | Box 8, Advertising | [optional] |
| **car_and_truck** | **Float** | Box 9, Car and truck expenses | [optional] |
| **commissions** | **Float** | Box 10, Commissions and fees | [optional] |
| **contract_labor** | **Float** | Box 11, Contract labor | [optional] |
| **depletion** | **Float** | Box 12, Depletion | [optional] |
| **depreciation** | **Float** | Box 13, Depreciation | [optional] |
| **employee_benefits** | **Float** | Box 14, Employee benefit programs | [optional] |
| **insurance** | **Float** | Box 15, Insurance | [optional] |
| **mortgage_interest** | **Float** | Box 16a, Mortgage interest | [optional] |
| **other_interest** | **Float** | Box 16b, Other interest | [optional] |
| **legal** | **Float** | Box 17, Legal and professional services | [optional] |
| **office** | **Float** | Box 18, Office expense | [optional] |
| **pension** | **Float** | Box 19, Pension and profit-sharing plans | [optional] |
| **equipment_rent** | **Float** | Box 20a, Equipment rent | [optional] |
| **other_rent** | **Float** | Box 20b, Other rent | [optional] |
| **repairs** | **Float** | Box 21, Repairs and maintenance | [optional] |
| **supplies** | **Float** | Box 22, Supplies | [optional] |
| **taxes** | **Float** | Box 23, Taxes and licenses | [optional] |
| **travel** | **Float** | Box 24a, Travel | [optional] |
| **meals** | **Float** | Box 24b, Deductible meals | [optional] |
| **utilities** | **Float** | Box 25, Utilities | [optional] |
| **wages** | **Float** | Box 26, Wages | [optional] |
| **other_expenses** | [**Array&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 27, Other expenses | [optional] |
| **beginning_inventory** | **Float** | Box 35, Inventory at beginning of year | [optional] |
| **purchases** | **Float** | Box 36, Purchases | [optional] |
| **cost_of_labor** | **Float** | Box 37, Cost of labor | [optional] |
| **materials** | **Float** | Box 38, Materials and supplies | [optional] |
| **other_costs** | [**Array&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 39, Other costs | [optional] |
| **ending_inventory** | **Float** | Box 41, Inventory at end of year | [optional] |
| **capital_expenditures** | [**Array&lt;DateAmount&gt;**](DateAmount.md) | Capital expenditures, for use in calculating Depreciation | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::BusinessIncomeStatement.new(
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
  business_name: null,
  sales: null,
  returns: null,
  other_income: null,
  advertising: null,
  car_and_truck: null,
  commissions: null,
  contract_labor: null,
  depletion: null,
  depreciation: null,
  employee_benefits: null,
  insurance: null,
  mortgage_interest: null,
  other_interest: null,
  legal: null,
  office: null,
  pension: null,
  equipment_rent: null,
  other_rent: null,
  repairs: null,
  supplies: null,
  taxes: null,
  travel: null,
  meals: null,
  utilities: null,
  wages: null,
  other_expenses: null,
  beginning_inventory: null,
  purchases: null,
  cost_of_labor: null,
  materials: null,
  other_costs: null,
  ending_inventory: null,
  capital_expenditures: null
)
```

