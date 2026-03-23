# Tax1099Div

Dividends and Distributions, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-6th boxes)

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
**account_number** | **str** | Account number | [optional] 
**ordinary_dividends** | **float** | Box 1a, Total ordinary dividends | [optional] 
**qualified_dividends** | **float** | Box 1b, Qualified dividends | [optional] 
**total_capital_gain** | **float** | Box 2a, Total capital gain distributions | [optional] 
**unrecaptured1250_gain** | **float** | Box 2b, Unrecaptured Section 1250 gain | [optional] 
**section1202_gain** | **float** | Box 2c, Section 1202 gain | [optional] 
**collectibles_gain** | **float** | Box 2d, Collectibles (28%) gain | [optional] 
**section897_dividends** | **float** | Box 2e, Section 897 ordinary dividends | [optional] 
**section897_capital_gain** | **float** | Box 2f, Section 897 capital gain | [optional] 
**non_taxable_distribution** | **float** | Box 3, Nondividend distributions | [optional] 
**federal_tax_withheld** | **float** | Box 4, Federal income tax withheld | [optional] 
**section199_a_dividends** | **float** | Box 5, Section 199A dividends | [optional] 
**investment_expenses** | **float** | Box 6, Investment expenses | [optional] 
**foreign_tax_paid** | **float** | Box 7, Foreign tax paid | [optional] 
**foreign_country** | **str** | Box 8, Foreign country or U.S. possession | [optional] 
**cash_liquidation** | **float** | Box 9, Cash liquidation distributions | [optional] 
**non_cash_liquidation** | **float** | Box 10, Noncash liquidation distributions | [optional] 
**foreign_account_tax_compliance** | **bool** | Box 11, FATCA filing requirement | [optional] 
**tax_exempt_interest_dividend** | **float** | Box 12, Exempt-interest dividends | [optional] 
**specified_pab_interest_dividend** | **float** | Box 13, Specified private activity bond interest dividends | [optional] 
**state_and_local** | [**List[StateAndLocalTaxWithholding]**](StateAndLocalTaxWithholding.md) | Boxes 14-16, State and Local tax withholding | [optional] 
**foreign_incomes** | [**List[DescriptionAmount]**](DescriptionAmount.md) | Foreign income information | [optional] 
**state_tax_exempt_incomes** | [**List[DescriptionAmount]**](DescriptionAmount.md) | Tax exempt income state information | [optional] 
**second_tin_notice** | **bool** | Second TIN Notice | [optional] 

## Example

```python
from openapi_client.models.tax1099_div import Tax1099Div

# TODO update the JSON string below
json = "{}"
# create an instance of Tax1099Div from a JSON string
tax1099_div_instance = Tax1099Div.from_json(json)
# print the JSON string representation of the object
print(Tax1099Div.to_json())

# convert the object into a dict
tax1099_div_dict = tax1099_div_instance.to_dict()
# create an instance of Tax1099Div from a dict
tax1099_div_from_dict = Tax1099Div.from_dict(tax1099_div_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


