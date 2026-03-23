# TaxW2G

Certain Gambling Winnings, from PAYER (1st-3rd boxes as issuer) to WINNER (boxes 4th-6th and 9 as recipient)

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
**winnings** | **float** | Box 1, Reportable winnings | [optional] 
**date_won** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**type_of_wager** | **str** | Box 3, Type of wager | [optional] 
**federal_tax_withheld** | **float** | Box 4, Federal income tax withheld | [optional] 
**transaction** | **str** | Box 5, Transaction | [optional] 
**race** | **str** | Box 6, Race | [optional] 
**identical_winnings** | **float** | Box 7, Winnings from identical wagers | [optional] 
**cashier** | **str** | Box 8, Cashier | [optional] 
**window** | **str** | Box 10, Window | [optional] 
**first_id** | **str** | Box 11, First I.D. | [optional] 
**second_id** | **str** | Box 12, Second I.D. | [optional] 
**state_and_local** | [**List[StateAndLocalTaxWithholding]**](StateAndLocalTaxWithholding.md) | Boxes 13-18, State and Local tax withholding, use income fields for state (box 14) and local (box 16) winnings amounts | [optional] 

## Example

```python
from openapi_client.models.tax_w2_g import TaxW2G

# TODO update the JSON string below
json = "{}"
# create an instance of TaxW2G from a JSON string
tax_w2_g_instance = TaxW2G.from_json(json)
# print the JSON string representation of the object
print(TaxW2G.to_json())

# convert the object into a dict
tax_w2_g_dict = tax_w2_g_instance.to_dict()
# create an instance of TaxW2G from a dict
tax_w2_g_from_dict = TaxW2G.from_dict(tax_w2_g_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


