# IndividualName

First name, middle initial, last name, suffix fields. Japanese participants should send 'Kana' values in name fields using the character set defined by Zengin (Japanese Banks' Payment Clearing Network)

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**first** | **str** | First name | [optional] 
**middle** | **str** | Middle initial | [optional] 
**last** | **str** | Last name | [optional] 
**suffix** | **str** | Generational or academic suffix | [optional] 

## Example

```python
from openapi_client.models.individual_name import IndividualName

# TODO update the JSON string below
json = "{}"
# create an instance of IndividualName from a JSON string
individual_name_instance = IndividualName.from_json(json)
# print the JSON string representation of the object
print(IndividualName.to_json())

# convert the object into a dict
individual_name_dict = individual_name_instance.to_dict()
# create an instance of IndividualName from a dict
individual_name_from_dict = IndividualName.from_dict(individual_name_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


