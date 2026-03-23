# MonthAmount

Month and amount pair used on IRS Form 1099-K, etc.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**month** | [**MonthAbbreviation**](MonthAbbreviation.md) |  | [optional] 
**amount** | **float** | Amount | [optional] 

## Example

```python
from openapi_client.models.month_amount import MonthAmount

# TODO update the JSON string below
json = "{}"
# create an instance of MonthAmount from a JSON string
month_amount_instance = MonthAmount.from_json(json)
# print the JSON string representation of the object
print(MonthAmount.to_json())

# convert the object into a dict
month_amount_dict = month_amount_instance.to_dict()
# create an instance of MonthAmount from a dict
month_amount_from_dict = MonthAmount.from_dict(month_amount_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


