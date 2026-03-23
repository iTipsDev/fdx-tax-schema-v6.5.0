# NameAddress

Individual or business name with address

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**line1** | **str** | String of maximum length 64 | [optional] 
**line2** | **str** | String of maximum length 64 | [optional] 
**line3** | **str** | String of maximum length 64 | [optional] 
**city** | **str** | String of maximum length 64 | [optional] 
**region** | **str** | String of maximum length 64 | [optional] 
**postal_code** | **str** | Postal code | [optional] 
**country** | [**Iso3166CountryCode**](Iso3166CountryCode.md) |  | [optional] 
**name1** | **str** | Name line 1 | [optional] 
**name2** | **str** | Name line 2 | [optional] 

## Example

```python
from openapi_client.models.name_address import NameAddress

# TODO update the JSON string below
json = "{}"
# create an instance of NameAddress from a JSON string
name_address_instance = NameAddress.from_json(json)
# print the JSON string representation of the object
print(NameAddress.to_json())

# convert the object into a dict
name_address_dict = name_address_instance.to_dict()
# create an instance of NameAddress from a dict
name_address_from_dict = NameAddress.from_dict(name_address_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


