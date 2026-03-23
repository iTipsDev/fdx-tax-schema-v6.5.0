# CodeAmount

Code and amount pair used on IRS W-2, K-1, etc.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**code** | **str** | Code | [optional] 
**amount** | **float** | Amount | [optional] 

## Example

```python
from openapi_client.models.code_amount import CodeAmount

# TODO update the JSON string below
json = "{}"
# create an instance of CodeAmount from a JSON string
code_amount_instance = CodeAmount.from_json(json)
# print the JSON string representation of the object
print(CodeAmount.to_json())

# convert the object into a dict
code_amount_dict = code_amount_instance.to_dict()
# create an instance of CodeAmount from a dict
code_amount_from_dict = CodeAmount.from_dict(code_amount_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


