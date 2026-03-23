# FarmIncomeStatement

Farm Income Statement for IRS Form 1040 Schedule F

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**tax_year** | **int** | The four-digit year for which a tax form applies. FDX Tax data API was completed with v3.0 in fall of 2018 | [optional] 
**corrected** | **bool** | True to indicate this is a corrected tax form | [optional] 
**account_id** | **str** | Value for a unique identifier | [optional] 
**tax_form_id** | **str** | Value for a unique identifier | [optional] 
**tax_form_date** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**additional_information** | **str** | Additional explanation text or content about this tax form | [optional] 
**tax_form_type** | [**TaxFormType**](TaxFormType.md) |  | [optional] 
**issuer** | [**TaxParty**](TaxParty.md) |  | [optional] 
**recipient** | [**TaxParty**](TaxParty.md) |  | [optional] 
**attributes** | [**List[TaxFormAttribute]**](TaxFormAttribute.md) | Additional attributes for this tax form when defined fields are not available. Some specific additional attributes already defined by providers: Fields required by [IRS FIRE](https://www.irs.gov/e-file-providers/filing-information-returns-electronically-fire): Name Control, Type of Identification Number (EIN, SSN, ITIN, ATIN). (ATIN is tax ID number for pending adoptions.) Tax form provider field for taxpayer notification: Recipient Email Address. | [optional] 
**error** | [**Error**](Error.md) |  | [optional] 
**links** | [**HateoasLinks**](HateoasLinks.md) |  | [optional] 
**crop_or_activity** | **str** | Box A, Principal crop or activity | [optional] 
**sales** | **float** | Box 1a, Sales of livestock and other resale items | [optional] 
**cost_of_items_sold** | **float** | Box 1b, Cost or other basis of livestock or other items | [optional] 
**sales_of_raised** | **float** | Box 2, Sales of livestock, produce, grains, and other products you raised | [optional] 
**coop_distributions** | **float** | Box 3a, Cooperative distributions | [optional] 
**ag_program_payments** | **float** | Box 4a, Agricultural program payments | [optional] 
**ccc_loans** | **float** | Box 5a, Commodity Credit Corporation (CCC) loans reported under election | [optional] 
**crop_insurance_proceeds** | **float** | Box 6a, Crop insurance proceeds and federal crop disaster payments | [optional] 
**custom_hire_income** | **float** | Box 7, Custom hire (machine work) income | [optional] 
**other_income** | [**List[DescriptionAmount]**](DescriptionAmount.md) | Box 8, Other income | [optional] 
**car_and_truck** | **float** | Box 10, Car and truck expenses | [optional] 
**chemicals** | **float** | Box 11, Chemicals | [optional] 
**conservation** | **float** | Box 12, Conservation expenses | [optional] 
**custom_hire_expenses** | **float** | Box 13, Custom hire (machine work)  | [optional] 
**depreciation** | **float** | Box 14, Depreciation | [optional] 
**employee_benefit_programs** | **float** | Box 15, Employee benefit programs | [optional] 
**feed** | **float** | Box 16, Feed | [optional] 
**fertilizers** | **float** | Box 17, Fertilizers and lime | [optional] 
**freight** | **float** | Box 18, Freight and trucking | [optional] 
**fuel** | **float** | Box 19, Gasoline, fuel, and oil | [optional] 
**insurance** | **float** | Box 20, Insurance (other than health) | [optional] 
**mortgage_interest** | **float** | Box 21a, Mortgage Interest | [optional] 
**other_interest** | **float** | Box 21b, Other interest | [optional] 
**labor_hired** | **float** | Box 22, Labor hired | [optional] 
**pension** | **float** | Box 23, Pension and profit-sharing plans | [optional] 
**equipment_rent** | **float** | Box 24a, Rent or lease: Vehicles, machinery, equipment | [optional] 
**other_rent** | **float** | Box 24b, Rent or lease: Other | [optional] 
**repairs** | **float** | Box 25, Repairs and maintenance | [optional] 
**seeds** | **float** | Box 26, Seeds and plants | [optional] 
**storage** | **float** | Box 27, Storage and warehousing | [optional] 
**supplies** | **float** | Box 28, Supplies | [optional] 
**taxes** | **float** | Box 29, Taxes | [optional] 
**utilities** | **float** | Box 30, Utilities | [optional] 
**veterinary** | **float** | Box 31, Veterinary, breeding, and medicine | [optional] 
**other_expenses** | [**List[DescriptionAmount]**](DescriptionAmount.md) | Box 32, Other expenses | [optional] 
**capital_expenditures** | [**List[DateAmount]**](DateAmount.md) | Capital expenditures, for use in calculating Depreciation | [optional] 

## Example

```python
from openapi_client.models.farm_income_statement import FarmIncomeStatement

# TODO update the JSON string below
json = "{}"
# create an instance of FarmIncomeStatement from a JSON string
farm_income_statement_instance = FarmIncomeStatement.from_json(json)
# print the JSON string representation of the object
print(FarmIncomeStatement.to_json())

# convert the object into a dict
farm_income_statement_dict = farm_income_statement_instance.to_dict()
# create an instance of FarmIncomeStatement from a dict
farm_income_statement_from_dict = FarmIncomeStatement.from_dict(farm_income_statement_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


