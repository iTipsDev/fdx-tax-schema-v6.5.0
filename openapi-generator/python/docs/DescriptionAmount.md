# DescriptionAmount

Description and amount pair used on IRS W-2, etc.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**description** | **str** | Description | [optional] 
**amount** | **float** | Amount | [optional] 

## Example

```python
from openapi_client.models.description_amount import DescriptionAmount

# TODO update the JSON string below
json = "{}"
# create an instance of DescriptionAmount from a JSON string
description_amount_instance = DescriptionAmount.from_json(json)
# print the JSON string representation of the object
print(DescriptionAmount.to_json())

# convert the object into a dict
description_amount_dict = description_amount_instance.to_dict()
# create an instance of DescriptionAmount from a dict
description_amount_from_dict = DescriptionAmount.from_dict(description_amount_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


