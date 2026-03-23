# Address

U.S. domestic address or a foreign address with country other than 'US'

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

## Example

```python
from openapi_client.models.address import Address

# TODO update the JSON string below
json = "{}"
# create an instance of Address from a JSON string
address_instance = Address.from_json(json)
# print the JSON string representation of the object
print(Address.to_json())

# convert the object into a dict
address_dict = address_instance.to_dict()
# create an instance of Address from a dict
address_from_dict = Address.from_dict(address_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


