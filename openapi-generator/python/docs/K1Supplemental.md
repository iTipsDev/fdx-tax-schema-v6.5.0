# K1Supplemental

Supplemental Information for Form 1065 Schedule K-1 (Partnership) and Form 1120-S Schedule K-1 (S Corporation)

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**foreign_partnership** | **bool** | Foreign partnership | [optional] 
**farm_activity** | **bool** | Self-employment is from a farm activity, for Form 1065 Schedule K-1 Box 14 with code A | [optional] 
**other_income** | [**K1OtherIncome**](K1OtherIncome.md) |  | [optional] 
**other_deductions** | [**K1OtherDeductions**](K1OtherDeductions.md) |  | [optional] 
**alternative_minimum_tax** | [**K1AlternativeMinimumTax**](K1AlternativeMinimumTax.md) |  | [optional] 
**interest_income** | [**K1InterestIncome**](K1InterestIncome.md) |  | [optional] 

## Example

```python
from openapi_client.models.k1_supplemental import K1Supplemental

# TODO update the JSON string below
json = "{}"
# create an instance of K1Supplemental from a JSON string
k1_supplemental_instance = K1Supplemental.from_json(json)
# print the JSON string representation of the object
print(K1Supplemental.to_json())

# convert the object into a dict
k1_supplemental_dict = k1_supplemental_instance.to_dict()
# create an instance of K1Supplemental from a dict
k1_supplemental_from_dict = K1Supplemental.from_dict(k1_supplemental_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


