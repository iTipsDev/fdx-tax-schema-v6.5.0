# K1OtherDeductions

Supplemental Other Deduction Information for Form 1065 Schedule K-1 box 13 or Form 1120-S Schedule K-1 box 12

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**taxes** | **float** | Other taxes included in 1065 K-1 box 13 or 1120-S K-1 box 12 | [optional] 
**miscellaneous** | **float** | Other miscellaneous deductions included in 1065 K-1 box 13 or 1120-S K-1 box 12 | [optional] 
**retirement_plan_payments** | **float** | Retirement plan payments included in 1065 K-1 box 13 or 1120-S K-1 box 12 | [optional] 
**plan_type** | [**RetirementPlanType**](RetirementPlanType.md) |  | [optional] 

## Example

```python
from openapi_client.models.k1_other_deductions import K1OtherDeductions

# TODO update the JSON string below
json = "{}"
# create an instance of K1OtherDeductions from a JSON string
k1_other_deductions_instance = K1OtherDeductions.from_json(json)
# print the JSON string representation of the object
print(K1OtherDeductions.to_json())

# convert the object into a dict
k1_other_deductions_dict = k1_other_deductions_instance.to_dict()
# create an instance of K1OtherDeductions from a dict
k1_other_deductions_from_dict = K1OtherDeductions.from_dict(k1_other_deductions_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


