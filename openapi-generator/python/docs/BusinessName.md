# BusinessName

Name 1, Name 2

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name1** | **str** | Name line 1 | [optional] 
**name2** | **str** | Name line 2 | [optional] 

## Example

```python
from openapi_client.models.business_name import BusinessName

# TODO update the JSON string below
json = "{}"
# create an instance of BusinessName from a JSON string
business_name_instance = BusinessName.from_json(json)
# print the JSON string representation of the object
print(BusinessName.to_json())

# convert the object into a dict
business_name_dict = business_name_instance.to_dict()
# create an instance of BusinessName from a dict
business_name_from_dict = BusinessName.from_dict(business_name_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


