# Tax1099Ltc

Long-Term Care and Accelerated Death Benefits, from PAYER (1st-2nd boxes as issuer) to POLICY HOLDER (3rd-4th boxes as recipient)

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
**ltc_benefits** | **float** | Box 1, Gross long-term care benefits paid | [optional] 
**death_benefits** | **float** | Box 2, Accelerated death benefits paid | [optional] 
**per_diem** | **bool** | Box 3, Per diem | [optional] 
**reimbursed_amount** | **bool** | Box 3, Reimbursed amount | [optional] 
**insured_id** | **str** | INSURED&#39;S taxpayer identification no. | [optional] 
**insured_name_address** | [**NameAddress**](NameAddress.md) |  | [optional] 
**qualified_contract** | **bool** | Box 4, Qualified contract | [optional] 
**chronically_ill** | **bool** | Box 5, Chronically ill | [optional] 
**terminally_ill** | **bool** | Box 5, Terminally ill | [optional] 
**date_certified** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 

## Example

```python
from openapi_client.models.tax1099_ltc import Tax1099Ltc

# TODO update the JSON string below
json = "{}"
# create an instance of Tax1099Ltc from a JSON string
tax1099_ltc_instance = Tax1099Ltc.from_json(json)
# print the JSON string representation of the object
print(Tax1099Ltc.to_json())

# convert the object into a dict
tax1099_ltc_dict = tax1099_ltc_instance.to_dict()
# create an instance of Tax1099Ltc from a dict
tax1099_ltc_from_dict = Tax1099Ltc.from_dict(tax1099_ltc_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


