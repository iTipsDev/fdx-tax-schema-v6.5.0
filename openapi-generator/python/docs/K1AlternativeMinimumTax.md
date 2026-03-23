# K1AlternativeMinimumTax

Form 1065 and 1120-S Schedule K-1 supplemental alternative minimum tax information

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**leased_property_depreciation** | **float** | Leased personal property - accelerated depreciation pre-1987 amounts included in 1065 K-1 box 17 or 1120-S K-1 box 15 | [optional] 
**real_property_depreciation** | **float** | Real property - accelerated depreciation pre-1987 amounts included in 1065 K-1 box 17 or 1120-S K-1 box 15 | [optional] 
**oil_and_gas** | [**K1AlternativeMinimumTaxDrilling**](K1AlternativeMinimumTaxDrilling.md) |  | [optional] 
**geothermal** | [**K1AlternativeMinimumTaxDrilling**](K1AlternativeMinimumTaxDrilling.md) |  | [optional] 

## Example

```python
from openapi_client.models.k1_alternative_minimum_tax import K1AlternativeMinimumTax

# TODO update the JSON string below
json = "{}"
# create an instance of K1AlternativeMinimumTax from a JSON string
k1_alternative_minimum_tax_instance = K1AlternativeMinimumTax.from_json(json)
# print the JSON string representation of the object
print(K1AlternativeMinimumTax.to_json())

# convert the object into a dict
k1_alternative_minimum_tax_dict = k1_alternative_minimum_tax_instance.to_dict()
# create an instance of K1AlternativeMinimumTax from a dict
k1_alternative_minimum_tax_from_dict = K1AlternativeMinimumTax.from_dict(k1_alternative_minimum_tax_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


