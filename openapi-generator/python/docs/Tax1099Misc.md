# Tax1099Misc

Miscellaneous Income, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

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
**rents** | **float** | Box 1, Rents | [optional] 
**royalties** | **float** | Box 2, Royalties | [optional] 
**other_income** | **float** | Box 3, Other income | [optional] 
**federal_tax_withheld** | **float** | Box 4, Federal income tax withheld | [optional] 
**fishing_boat_proceeds** | **float** | Box 5, Fishing boat proceeds | [optional] 
**medical_health_payment** | **float** | Box 6, Medical and health care payments | [optional] 
**payer_direct_sales** | **bool** | Box 7, Payer made direct sales of $5,000 or more of consumer products to a buyer (recipient) for resale | [optional] 
**substitute_payments** | **float** | Box 8, Substitute payments in lieu of dividends or interest | [optional] 
**crop_insurance** | **float** | Box 9, Crop insurance proceeds | [optional] 
**second_tin_notice** | **bool** | Second TIN Notice | [optional] 
**gross_attorney** | **float** | Box 10, Gross proceeds paid to an attorney | [optional] 
**fish_purchased** | **float** | Box 11, Fish purchased for resale | [optional] 
**section409_a_deferrals** | **float** | Box 12, Section 409A deferrals | [optional] 
**foreign_account_tax_compliance** | **bool** | Box 13, FATCA filing requirement | [optional] 
**excess_golden** | **float** | Box 14, Excess golden parachute payments. Moved to 1099-NEC Box 3 for tax year 2025 | [optional] 
**non_qualified_deferred_compensation** | **float** | Box 15, Nonqualified Deferred Compensation | [optional] 
**state_and_local** | [**List[StateAndLocalTaxWithholding]**](StateAndLocalTaxWithholding.md) | Boxes 16-18, State and Local tax withholding | [optional] 

## Example

```python
from openapi_client.models.tax1099_misc import Tax1099Misc

# TODO update the JSON string below
json = "{}"
# create an instance of Tax1099Misc from a JSON string
tax1099_misc_instance = Tax1099Misc.from_json(json)
# print the JSON string representation of the object
print(Tax1099Misc.to_json())

# convert the object into a dict
tax1099_misc_dict = tax1099_misc_instance.to_dict()
# create an instance of Tax1099Misc from a dict
tax1099_misc_from_dict = Tax1099Misc.from_dict(tax1099_misc_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


