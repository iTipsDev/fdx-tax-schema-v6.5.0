# Tax1099ConsolidatedStatement

Various tax-related items reported on consolidated brokerage or mutual fund statements not on the base 1099 forms. The component 1099 forms are delivered as their own Tax1099Xxx entities as usual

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
**margin_interest_paid** | **float** | Interest paid on margin account | [optional] 
**payment_in_lieu_paid** | **float** | Payment in lieu of dividends paid | [optional] 
**advisor_fees_paid** | **float** | Advisor fees paid | [optional] 
**other_fees_paid** | **float** | Other fees paid | [optional] 
**corporate_bond_interest_paid** | **float** | Accrued Interest Paid offset to form 1099-INT box 1, Corporate bond interest income | [optional] 
**us_bond_interest_paid** | **float** | Accrued Interest Paid offset to form 1099-INT box 3, accrued U.S. Treasury Notes and Bonds interest income | [optional] 
**tax_exempt_interest_paid** | **float** | Accrued Interest Paid offset to form 1099-INT box 8, tax exempt interest income from municipal bonds | [optional] 
**specified_pab_interest_paid** | **float** | Accrued Interest Paid offset to form 1099-INT box 9, tax exempt interest income from Private Activity Bonds | [optional] 

## Example

```python
from openapi_client.models.tax1099_consolidated_statement import Tax1099ConsolidatedStatement

# TODO update the JSON string below
json = "{}"
# create an instance of Tax1099ConsolidatedStatement from a JSON string
tax1099_consolidated_statement_instance = Tax1099ConsolidatedStatement.from_json(json)
# print the JSON string representation of the object
print(Tax1099ConsolidatedStatement.to_json())

# convert the object into a dict
tax1099_consolidated_statement_dict = tax1099_consolidated_statement_instance.to_dict()
# create an instance of Tax1099ConsolidatedStatement from a dict
tax1099_consolidated_statement_from_dict = Tax1099ConsolidatedStatement.from_dict(tax1099_consolidated_statement_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


