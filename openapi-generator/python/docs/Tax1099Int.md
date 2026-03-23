# Tax1099Int

Interest Income, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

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
**foreign_account_tax_compliance** | **bool** | FATCA filing requirement | [optional] 
**account_number** | **str** | Account number | [optional] 
**payer_rtn** | **str** | Payer&#39;s RTN | [optional] 
**interest_income** | **float** | Box 1, Interest income | [optional] 
**early_withdrawal_penalty** | **float** | Box 2, Early withdrawal penalty | [optional] 
**us_bond_interest** | **float** | Box 3, Interest on U.S. Savings Bonds and Treasury obligations | [optional] 
**federal_tax_withheld** | **float** | Box 4, Federal income tax withheld | [optional] 
**investment_expenses** | **float** | Box 5, Investment expenses | [optional] 
**foreign_tax_paid** | **float** | Box 6, Foreign tax paid | [optional] 
**foreign_country** | **str** | Box 7, Foreign country or U.S. possession | [optional] 
**tax_exempt_interest** | **float** | Box 8, Tax-exempt interest | [optional] 
**specified_pab_interest** | **float** | Box 9, Specified private activity bond interest | [optional] 
**market_discount** | **float** | Box 10, Market discount | [optional] 
**bond_premium** | **float** | Box 11, Bond premium | [optional] 
**us_bond_premium** | **float** | Box 12, Bond premium on Treasury obligations | [optional] 
**tax_exempt_bond_premium** | **float** | Box 13, Bond premium on tax-exempt bond | [optional] 
**cusip_number** | **str** | Box 14, Tax-exempt bond CUSIP no. | [optional] 
**state_and_local** | [**List[StateAndLocalTaxWithholding]**](StateAndLocalTaxWithholding.md) | Boxes 15-17, State and Local tax withholding | [optional] 
**foreign_incomes** | [**List[DescriptionAmount]**](DescriptionAmount.md) | Supplemental foreign income amount information (description is country) | [optional] 
**state_tax_exempt_income** | [**List[DescriptionAmount]**](DescriptionAmount.md) | Supplemental tax-exempt income by state (description is state) | [optional] 
**second_tin_notice** | **bool** | Second TIN Notice | [optional] 

## Example

```python
from openapi_client.models.tax1099_int import Tax1099Int

# TODO update the JSON string below
json = "{}"
# create an instance of Tax1099Int from a JSON string
tax1099_int_instance = Tax1099Int.from_json(json)
# print the JSON string representation of the object
print(Tax1099Int.to_json())

# convert the object into a dict
tax1099_int_dict = tax1099_int_instance.to_dict()
# create an instance of Tax1099Int from a dict
tax1099_int_from_dict = Tax1099Int.from_dict(tax1099_int_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


