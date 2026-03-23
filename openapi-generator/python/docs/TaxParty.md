# TaxParty

Legal entity for issuer or recipient, used across all tax forms

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**tin** | **str** | Issuer or recipient Tax Identification Number. The issuer TIN should normally not be truncated or masked. The recipient TIN may be truncated or masked on this recipient copy (though the full TIN will be filed on IRS copy). Usually EIN for issuer and SSN for recipient | [optional] 
**party_type** | [**TaxPartyType**](TaxPartyType.md) |  | [optional] 
**individual_name** | [**IndividualName**](IndividualName.md) |  | [optional] 
**business_name** | [**BusinessName**](BusinessName.md) |  | [optional] 
**address** | [**Address**](Address.md) |  | [optional] 
**phone** | [**TelephoneNumberPlusExtension**](TelephoneNumberPlusExtension.md) |  | [optional] 
**email** | **str** | Issuer or recipient email address. (Additional information, not part of IRS forms) | [optional] 

## Example

```python
from openapi_client.models.tax_party import TaxParty

# TODO update the JSON string below
json = "{}"
# create an instance of TaxParty from a JSON string
tax_party_instance = TaxParty.from_json(json)
# print the JSON string representation of the object
print(TaxParty.to_json())

# convert the object into a dict
tax_party_dict = tax_party_instance.to_dict()
# create an instance of TaxParty from a dict
tax_party_from_dict = TaxParty.from_dict(tax_party_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


