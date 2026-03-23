# Tax1099Qa

Distributions From ABLE Accounts, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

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
**gross_distribution** | **float** | Box 1, Gross distribution | [optional] 
**earnings** | **float** | Box 2, Earnings | [optional] 
**basis** | **float** | Box 3, Basis | [optional] 
**program_transfer** | **bool** | Box 4, Program-to-program transfer | [optional] 
**terminated** | **bool** | Box 5, Check if ABLE account terminated in current year | [optional] 
**not_beneficiary** | **bool** | Box 6, Check if the recipient is not the designated beneficiary | [optional] 

## Example

```python
from openapi_client.models.tax1099_qa import Tax1099Qa

# TODO update the JSON string below
json = "{}"
# create an instance of Tax1099Qa from a JSON string
tax1099_qa_instance = Tax1099Qa.from_json(json)
# print the JSON string representation of the object
print(Tax1099Qa.to_json())

# convert the object into a dict
tax1099_qa_dict = tax1099_qa_instance.to_dict()
# create an instance of Tax1099Qa from a dict
tax1099_qa_from_dict = Tax1099Qa.from_dict(tax1099_qa_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


