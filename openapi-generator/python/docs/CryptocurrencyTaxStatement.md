# CryptocurrencyTaxStatement

Array of cryptocurrency gains and losses. Replaced summer of 2025 by Tax1099Da for IRS form 1099-DA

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
**gains_and_losses** | [**List[CryptocurrencyGainOrLoss]**](CryptocurrencyGainOrLoss.md) | The list of cryptocurrency gains and losses | [optional] 

## Example

```python
from openapi_client.models.cryptocurrency_tax_statement import CryptocurrencyTaxStatement

# TODO update the JSON string below
json = "{}"
# create an instance of CryptocurrencyTaxStatement from a JSON string
cryptocurrency_tax_statement_instance = CryptocurrencyTaxStatement.from_json(json)
# print the JSON string representation of the object
print(CryptocurrencyTaxStatement.to_json())

# convert the object into a dict
cryptocurrency_tax_statement_dict = cryptocurrency_tax_statement_instance.to_dict()
# create an instance of CryptocurrencyTaxStatement from a dict
cryptocurrency_tax_statement_from_dict = CryptocurrencyTaxStatement.from_dict(cryptocurrency_tax_statement_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


