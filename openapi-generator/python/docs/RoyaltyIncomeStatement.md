# RoyaltyIncomeStatement

Royalty Income Statement for IRS Form 1040 Schedule E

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
**property_address** | [**Address**](Address.md) |  | [optional] 
**royalties** | **float** | Box 3, Royalties received | [optional] 
**advertising** | **float** | Box 5, Advertising | [optional] 
**auto** | **float** | Box 6, Auto and travel | [optional] 
**cleaning** | **float** | Box 7, Cleaning and maintenance | [optional] 
**commissions** | **float** | Box 8, Commissions | [optional] 
**insurance** | **float** | Box 9, Insurance | [optional] 
**legal** | **float** | Box 10, Legal and other professional fees | [optional] 
**management_fees** | **float** | Box 11, Management fees | [optional] 
**mortgage_interest** | **float** | Box 12, Mortgage interest paid to banks, etc. | [optional] 
**other_interest** | **float** | Box 13, Other interest | [optional] 
**repairs** | **float** | Box 14, Repairs | [optional] 
**supplies** | **float** | Box 15, Supplies | [optional] 
**taxes** | **float** | Box 16, Taxes | [optional] 
**utilities** | **float** | Box 17, Utilities | [optional] 
**depletion_expense** | **float** | Box 18, Depletion | [optional] 
**other_expenses** | [**List[DescriptionAmount]**](DescriptionAmount.md) | Box 19, Other expenses | [optional] 
**capital_expenditures** | [**List[DateAmount]**](DateAmount.md) | Capital expenditures, for use in calculating Depreciation | [optional] 

## Example

```python
from openapi_client.models.royalty_income_statement import RoyaltyIncomeStatement

# TODO update the JSON string below
json = "{}"
# create an instance of RoyaltyIncomeStatement from a JSON string
royalty_income_statement_instance = RoyaltyIncomeStatement.from_json(json)
# print the JSON string representation of the object
print(RoyaltyIncomeStatement.to_json())

# convert the object into a dict
royalty_income_statement_dict = royalty_income_statement_instance.to_dict()
# create an instance of RoyaltyIncomeStatement from a dict
royalty_income_statement_from_dict = RoyaltyIncomeStatement.from_dict(royalty_income_statement_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


