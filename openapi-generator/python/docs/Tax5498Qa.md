# Tax5498Qa

ABLE Account Contribution Information, from ISSUER (1st-2nd boxes) to BENEFICIARY (3rd-4th boxes as recipient)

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
**able_contributions** | **float** | Box 1, ABLE contributions | [optional] 
**rollovers** | **float** | Box 2, ABLE to ABLE Rollovers | [optional] 
**cumulative_contributions** | **float** | Box 3, Cumulative contributions | [optional] 
**fair_market_value** | **float** | Box 4, Fair market value | [optional] 
**opened_in_tax_year** | **bool** | Box 5, Check if account opened in current tax year | [optional] 
**basis_of_disability_code** | **str** | Box 6, Basis of eligibility | [optional] 
**type_of_disability_code** | **str** | Box 7, Code | [optional] 

## Example

```python
from openapi_client.models.tax5498_qa import Tax5498Qa

# TODO update the JSON string below
json = "{}"
# create an instance of Tax5498Qa from a JSON string
tax5498_qa_instance = Tax5498Qa.from_json(json)
# print the JSON string representation of the object
print(Tax5498Qa.to_json())

# convert the object into a dict
tax5498_qa_dict = tax5498_qa_instance.to_dict()
# create an instance of Tax5498Qa from a dict
tax5498_qa_from_dict = Tax5498Qa.from_dict(tax5498_qa_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


