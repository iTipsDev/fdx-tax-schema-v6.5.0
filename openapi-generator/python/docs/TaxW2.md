# TaxW2

Wage and Tax Statement, from Employer (boxes b-c as issuer) to Employee (boxes a, e-f as recipient)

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
**control_number** | **str** | Box d, Control number | [optional] 
**wages** | **float** | Box 1, Wages, tips, other compensation | [optional] 
**federal_tax_withheld** | **float** | Box 2, Federal income tax withheld | [optional] 
**social_security_wages** | **float** | Box 3, Social security wages | [optional] 
**social_security_tax_withheld** | **float** | Box 4, Social security tax withheld | [optional] 
**medicare_wages** | **float** | Box 5, Medicare wages and tips | [optional] 
**medicare_tax_withheld** | **float** | Box 6, Medicare tax withheld | [optional] 
**social_security_tips** | **float** | Box 7, Social security tips | [optional] 
**allocated_tips** | **float** | Box 8, Allocated tips | [optional] 
**dependent_care_benefit** | **float** | Box 10, Dependent care benefits | [optional] 
**non_qualified_plan** | **float** | Box 11, Nonqualified plans | [optional] 
**codes** | [**List[CodeAmount]**](CodeAmount.md) | Box 12, Codes and amounts | [optional] 
**statutory** | **bool** | Box 13, Statutory employee | [optional] 
**retirement_plan** | **bool** | Box 13, Retirement plan | [optional] 
**third_party_sick_pay** | **bool** | Box 13, Third-party sick pay | [optional] 
**espp_qualified** | **float** | Employee Stock Purchase Plan Qualified Disposition amount | [optional] 
**espp_non_qualified** | **float** | Employee Stock Purchase Plan Nonqualified Disposition amount | [optional] 
**other** | [**List[DescriptionAmount]**](DescriptionAmount.md) | Box 14, Other descriptions and amounts | [optional] 
**state_and_local** | [**List[StateAndLocalTaxWithholding]**](StateAndLocalTaxWithholding.md) | Boxes 15-20, State and Local tax withholding | [optional] 

## Example

```python
from openapi_client.models.tax_w2 import TaxW2

# TODO update the JSON string below
json = "{}"
# create an instance of TaxW2 from a JSON string
tax_w2_instance = TaxW2.from_json(json)
# print the JSON string representation of the object
print(TaxW2.to_json())

# convert the object into a dict
tax_w2_dict = tax_w2_instance.to_dict()
# create an instance of TaxW2 from a dict
tax_w2_from_dict = TaxW2.from_dict(tax_w2_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


