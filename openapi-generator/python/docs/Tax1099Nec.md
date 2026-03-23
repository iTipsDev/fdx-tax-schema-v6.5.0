# Tax1099Nec

Non-Employee Compensation, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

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
**second_tin_notice** | **bool** | Second TIN Notice | [optional] 
**non_employee_compensation** | **float** | Box 1, Nonemployee compensation | [optional] 
**payer_direct_sales** | **bool** | Box 2, Payer made direct sales of $5,000 or more of consumer products to a buyer (recipient) for resale | [optional] 
**excess_golden** | **float** | Box 3, Excess golden parachute payments, added for tax year 2025 | [optional] 
**federal_tax_withheld** | **float** | Box 4, Federal income tax withheld | [optional] 
**state_and_local** | [**List[StateAndLocalTaxWithholding]**](StateAndLocalTaxWithholding.md) | Boxes 5-7, State and Local tax withholding | [optional] 

## Example

```python
from openapi_client.models.tax1099_nec import Tax1099Nec

# TODO update the JSON string below
json = "{}"
# create an instance of Tax1099Nec from a JSON string
tax1099_nec_instance = Tax1099Nec.from_json(json)
# print the JSON string representation of the object
print(Tax1099Nec.to_json())

# convert the object into a dict
tax1099_nec_dict = tax1099_nec_instance.to_dict()
# create an instance of Tax1099Nec from a dict
tax1099_nec_from_dict = Tax1099Nec.from_dict(tax1099_nec_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


