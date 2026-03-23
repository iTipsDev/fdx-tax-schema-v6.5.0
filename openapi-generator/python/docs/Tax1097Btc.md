# Tax1097Btc

Bond Tax Credit, from FORM 1097-BTC ISSUER (1st-2nd boxes) to RECIPIENT (3rd-6th boxes)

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
**filing_for_credit** | **bool** | Form 1097-BTC issuer is: Issuer of bond or its agent filing current year Form 1097-BTC for credit being reported | [optional] 
**as_nominee** | **bool** | Form 1097-BTC issuer is: An entity or a person that received or should have received a current year Form 1097-BTC and is distributing part or all of that credit to others | [optional] 
**total** | **float** | Box 1, Total | [optional] 
**bond_code** | **str** | Box 2a, Code | [optional] 
**unique_id** | **str** | Box 2b, Unique Identifier | [optional] 
**bond_type** | **str** | Box 3, Bond type | [optional] 
**amounts** | [**List[MonthAmount]**](MonthAmount.md) | Box 5, Amounts by month | [optional] 
**comments** | **str** | Box 6, Comments | [optional] 

## Example

```python
from openapi_client.models.tax1097_btc import Tax1097Btc

# TODO update the JSON string below
json = "{}"
# create an instance of Tax1097Btc from a JSON string
tax1097_btc_instance = Tax1097Btc.from_json(json)
# print the JSON string representation of the object
print(Tax1097Btc.to_json())

# convert the object into a dict
tax1097_btc_dict = tax1097_btc_instance.to_dict()
# create an instance of Tax1097Btc from a dict
tax1097_btc_from_dict = Tax1097Btc.from_dict(tax1097_btc_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


