# FiAttribute

Financial Institution provider-specific attribute

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | **str** | Name of attribute | [optional] 
**value** | **str** | Value of attribute | [optional] 

## Example

```python
from openapi_client.models.fi_attribute import FiAttribute

# TODO update the JSON string below
json = "{}"
# create an instance of FiAttribute from a JSON string
fi_attribute_instance = FiAttribute.from_json(json)
# print the JSON string representation of the object
print(FiAttribute.to_json())

# convert the object into a dict
fi_attribute_dict = fi_attribute_instance.to_dict()
# create an instance of FiAttribute from a dict
fi_attribute_from_dict = FiAttribute.from_dict(fi_attribute_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


