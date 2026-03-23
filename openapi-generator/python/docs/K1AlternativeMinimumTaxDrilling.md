# K1AlternativeMinimumTaxDrilling

Supplemental Alternative Minimum Tax Information for Oil and Gas or Geothermal drilling for Form 1065 Schedule K-1 box 17 or Form 1120-S Schedule K-1 box 15

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**gross_income** | **float** | Oil and gas or Geothermal gross income included in 1065 K-1 box 17 or 1120-S K-1 box 15 | [optional] 
**deductions** | **float** | Oil and gas or Geothermal deductions included in 1065 K-1 box 17 or 1120-S K-1 box 15 | [optional] 
**excess_idc** | **float** | Oil and gas or Geothermal excess Intangible Drilling Costs (IDC) included in 1065 K-1 box 17 or 1120-S K-1 box 15 | [optional] 
**excess_depletion** | **float** | Oil and gas excess depletion included in 1065 K-1 box 17 or 1120-S K-1 box 15 | [optional] 

## Example

```python
from openapi_client.models.k1_alternative_minimum_tax_drilling import K1AlternativeMinimumTaxDrilling

# TODO update the JSON string below
json = "{}"
# create an instance of K1AlternativeMinimumTaxDrilling from a JSON string
k1_alternative_minimum_tax_drilling_instance = K1AlternativeMinimumTaxDrilling.from_json(json)
# print the JSON string representation of the object
print(K1AlternativeMinimumTaxDrilling.to_json())

# convert the object into a dict
k1_alternative_minimum_tax_drilling_dict = k1_alternative_minimum_tax_drilling_instance.to_dict()
# create an instance of K1AlternativeMinimumTaxDrilling from a dict
k1_alternative_minimum_tax_drilling_from_dict = K1AlternativeMinimumTaxDrilling.from_dict(k1_alternative_minimum_tax_drilling_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


