# TaxW2C

IRS form W-2c, Corrected Wage and Tax Statement, from Employer (boxes a-b as issuer) to Employee (boxes d, h-i as recipient)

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
**corrected_tin_or_name** | **bool** | Box e, Corrected SSN and/or name | [optional] 
**previous_employee_tin** | **str** | Box f, Employee&#39;s previously reported SSN | [optional] 
**previous_employee_name** | [**IndividualName**](IndividualName.md) |  | [optional] 
**original_w2** | [**TaxW2**](TaxW2.md) |  | [optional] 
**corrected_w2** | [**TaxW2**](TaxW2.md) |  | [optional] 

## Example

```python
from openapi_client.models.tax_w2_c import TaxW2C

# TODO update the JSON string below
json = "{}"
# create an instance of TaxW2C from a JSON string
tax_w2_c_instance = TaxW2C.from_json(json)
# print the JSON string representation of the object
print(TaxW2C.to_json())

# convert the object into a dict
tax_w2_c_dict = tax_w2_c_instance.to_dict()
# create an instance of TaxW2C from a dict
tax_w2_c_from_dict = TaxW2C.from_dict(tax_w2_c_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


