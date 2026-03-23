# BusinessIncomeStatement

Business Income Statement for IRS Form 1040 Schedule C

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
**business_name** | **str** | Box C, Business name | [optional] 
**sales** | **float** | Box 1, Gross receipts or sales | [optional] 
**returns** | **float** | Box 2, Returns and allowances | [optional] 
**other_income** | [**List[DescriptionAmount]**](DescriptionAmount.md) | Box 6, Other income, including federal and state gasoline or fuel tax credit or refund | [optional] 
**advertising** | **float** | Box 8, Advertising | [optional] 
**car_and_truck** | **float** | Box 9, Car and truck expenses | [optional] 
**commissions** | **float** | Box 10, Commissions and fees | [optional] 
**contract_labor** | **float** | Box 11, Contract labor | [optional] 
**depletion** | **float** | Box 12, Depletion | [optional] 
**depreciation** | **float** | Box 13, Depreciation | [optional] 
**employee_benefits** | **float** | Box 14, Employee benefit programs | [optional] 
**insurance** | **float** | Box 15, Insurance | [optional] 
**mortgage_interest** | **float** | Box 16a, Mortgage interest | [optional] 
**other_interest** | **float** | Box 16b, Other interest | [optional] 
**legal** | **float** | Box 17, Legal and professional services | [optional] 
**office** | **float** | Box 18, Office expense | [optional] 
**pension** | **float** | Box 19, Pension and profit-sharing plans | [optional] 
**equipment_rent** | **float** | Box 20a, Equipment rent | [optional] 
**other_rent** | **float** | Box 20b, Other rent | [optional] 
**repairs** | **float** | Box 21, Repairs and maintenance | [optional] 
**supplies** | **float** | Box 22, Supplies | [optional] 
**taxes** | **float** | Box 23, Taxes and licenses | [optional] 
**travel** | **float** | Box 24a, Travel | [optional] 
**meals** | **float** | Box 24b, Deductible meals | [optional] 
**utilities** | **float** | Box 25, Utilities | [optional] 
**wages** | **float** | Box 26, Wages | [optional] 
**other_expenses** | [**List[DescriptionAmount]**](DescriptionAmount.md) | Box 27, Other expenses | [optional] 
**beginning_inventory** | **float** | Box 35, Inventory at beginning of year | [optional] 
**purchases** | **float** | Box 36, Purchases | [optional] 
**cost_of_labor** | **float** | Box 37, Cost of labor | [optional] 
**materials** | **float** | Box 38, Materials and supplies | [optional] 
**other_costs** | [**List[DescriptionAmount]**](DescriptionAmount.md) | Box 39, Other costs | [optional] 
**ending_inventory** | **float** | Box 41, Inventory at end of year | [optional] 
**capital_expenditures** | [**List[DateAmount]**](DateAmount.md) | Capital expenditures, for use in calculating Depreciation | [optional] 

## Example

```python
from openapi_client.models.business_income_statement import BusinessIncomeStatement

# TODO update the JSON string below
json = "{}"
# create an instance of BusinessIncomeStatement from a JSON string
business_income_statement_instance = BusinessIncomeStatement.from_json(json)
# print the JSON string representation of the object
print(BusinessIncomeStatement.to_json())

# convert the object into a dict
business_income_statement_dict = business_income_statement_instance.to_dict()
# create an instance of BusinessIncomeStatement from a dict
business_income_statement_from_dict = BusinessIncomeStatement.from_dict(business_income_statement_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


