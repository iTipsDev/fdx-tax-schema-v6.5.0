# Tax1099Oid

Original Issue Discount, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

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
**original_issue_discount** | **float** | Box 1, Original issue discount | [optional] 
**other_periodic_interest** | **float** | Box 2, Other periodic interest | [optional] 
**early_withdrawal_penalty** | **float** | Box 3, Early withdrawal penalty | [optional] 
**federal_tax_withheld** | **float** | Box 4, Federal income tax withheld | [optional] 
**market_discount** | **float** | Box 5, Market discount | [optional] 
**acquisition_premium** | **float** | Box 6, Acquisition premium | [optional] 
**oid_description** | **str** | Box 7, Description | [optional] 
**discount_on_treasury_obligations** | **float** | Box 8, Original issue discount on U.S. Treasury obligations | [optional] 
**investment_expenses** | **float** | Box 9, Investment expenses | [optional] 
**bond_premium** | **float** | Box 10, Bond premium | [optional] 
**tax_exempt_oid** | **float** | Box 11, Tax-exempt OID | [optional] 
**state_and_local** | [**List[StateAndLocalTaxWithholding]**](StateAndLocalTaxWithholding.md) | Boxes 12-14, State and Local tax withheld | [optional] 
**state_exempt_oid** | [**List[DescriptionAmount]**](DescriptionAmount.md) | Supplemental: State name and tax-exempt OID by state | [optional] 
**second_tin_notice** | **bool** | Second TIN Notice | [optional] 

## Example

```python
from openapi_client.models.tax1099_oid import Tax1099Oid

# TODO update the JSON string below
json = "{}"
# create an instance of Tax1099Oid from a JSON string
tax1099_oid_instance = Tax1099Oid.from_json(json)
# print the JSON string representation of the object
print(Tax1099Oid.to_json())

# convert the object into a dict
tax1099_oid_dict = tax1099_oid_instance.to_dict()
# create an instance of Tax1099Oid from a dict
tax1099_oid_from_dict = Tax1099Oid.from_dict(tax1099_oid_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


