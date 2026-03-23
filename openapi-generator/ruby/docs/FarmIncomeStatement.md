# OpenapiClient::FarmIncomeStatement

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
| **crop_or_activity** | **String** | Box A, Principal crop or activity | [optional] |
| **sales** | **Float** | Box 1a, Sales of livestock and other resale items | [optional] |
| **cost_of_items_sold** | **Float** | Box 1b, Cost or other basis of livestock or other items | [optional] |
| **sales_of_raised** | **Float** | Box 2, Sales of livestock, produce, grains, and other products you raised | [optional] |
| **coop_distributions** | **Float** | Box 3a, Cooperative distributions | [optional] |
| **ag_program_payments** | **Float** | Box 4a, Agricultural program payments | [optional] |
| **ccc_loans** | **Float** | Box 5a, Commodity Credit Corporation (CCC) loans reported under election | [optional] |
| **crop_insurance_proceeds** | **Float** | Box 6a, Crop insurance proceeds and federal crop disaster payments | [optional] |
| **custom_hire_income** | **Float** | Box 7, Custom hire (machine work) income | [optional] |
| **other_income** | [**Array&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 8, Other income | [optional] |
| **car_and_truck** | **Float** | Box 10, Car and truck expenses | [optional] |
| **chemicals** | **Float** | Box 11, Chemicals | [optional] |
| **conservation** | **Float** | Box 12, Conservation expenses | [optional] |
| **custom_hire_expenses** | **Float** | Box 13, Custom hire (machine work)  | [optional] |
| **depreciation** | **Float** | Box 14, Depreciation | [optional] |
| **employee_benefit_programs** | **Float** | Box 15, Employee benefit programs | [optional] |
| **feed** | **Float** | Box 16, Feed | [optional] |
| **fertilizers** | **Float** | Box 17, Fertilizers and lime | [optional] |
| **freight** | **Float** | Box 18, Freight and trucking | [optional] |
| **fuel** | **Float** | Box 19, Gasoline, fuel, and oil | [optional] |
| **insurance** | **Float** | Box 20, Insurance (other than health) | [optional] |
| **mortgage_interest** | **Float** | Box 21a, Mortgage Interest | [optional] |
| **other_interest** | **Float** | Box 21b, Other interest | [optional] |
| **labor_hired** | **Float** | Box 22, Labor hired | [optional] |
| **pension** | **Float** | Box 23, Pension and profit-sharing plans | [optional] |
| **equipment_rent** | **Float** | Box 24a, Rent or lease: Vehicles, machinery, equipment | [optional] |
| **other_rent** | **Float** | Box 24b, Rent or lease: Other | [optional] |
| **repairs** | **Float** | Box 25, Repairs and maintenance | [optional] |
| **seeds** | **Float** | Box 26, Seeds and plants | [optional] |
| **storage** | **Float** | Box 27, Storage and warehousing | [optional] |
| **supplies** | **Float** | Box 28, Supplies | [optional] |
| **taxes** | **Float** | Box 29, Taxes | [optional] |
| **utilities** | **Float** | Box 30, Utilities | [optional] |
| **veterinary** | **Float** | Box 31, Veterinary, breeding, and medicine | [optional] |
| **other_expenses** | [**Array&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 32, Other expenses | [optional] |
| **capital_expenditures** | [**Array&lt;DateAmount&gt;**](DateAmount.md) | Capital expenditures, for use in calculating Depreciation | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::FarmIncomeStatement.new(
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
  crop_or_activity: null,
  sales: null,
  cost_of_items_sold: null,
  sales_of_raised: null,
  coop_distributions: null,
  ag_program_payments: null,
  ccc_loans: null,
  crop_insurance_proceeds: null,
  custom_hire_income: null,
  other_income: null,
  car_and_truck: null,
  chemicals: null,
  conservation: null,
  custom_hire_expenses: null,
  depreciation: null,
  employee_benefit_programs: null,
  feed: null,
  fertilizers: null,
  freight: null,
  fuel: null,
  insurance: null,
  mortgage_interest: null,
  other_interest: null,
  labor_hired: null,
  pension: null,
  equipment_rent: null,
  other_rent: null,
  repairs: null,
  seeds: null,
  storage: null,
  supplies: null,
  taxes: null,
  utilities: null,
  veterinary: null,
  other_expenses: null,
  capital_expenditures: null
)
```

