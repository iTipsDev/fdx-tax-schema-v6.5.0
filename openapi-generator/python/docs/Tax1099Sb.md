# Tax1099Sb

Seller's Investment in Life Insurance Contract, from ISSUER (1st-2nd boxes) to SELLER (3rd-4th boxes as recipient)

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
**policy_number** | **str** | Policy number | [optional] 
**contract_investment** | **float** | Box 1, Investment in contract | [optional] 
**surrender_amount** | **float** | Box 2, Surrender amount | [optional] 
**contact_name_address** | [**NameAddressPhone**](NameAddressPhone.md) |  | [optional] 

## Example

```python
from openapi_client.models.tax1099_sb import Tax1099Sb

# TODO update the JSON string below
json = "{}"
# create an instance of Tax1099Sb from a JSON string
tax1099_sb_instance = Tax1099Sb.from_json(json)
# print the JSON string representation of the object
print(Tax1099Sb.to_json())

# convert the object into a dict
tax1099_sb_dict = tax1099_sb_instance.to_dict()
# create an instance of Tax1099Sb from a dict
tax1099_sb_from_dict = Tax1099Sb.from_dict(tax1099_sb_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


