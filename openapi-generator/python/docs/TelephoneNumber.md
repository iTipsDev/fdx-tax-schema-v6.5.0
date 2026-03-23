# TelephoneNumber

Standard for international phone numbers

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**type** | [**TelephoneNumberPurpose**](TelephoneNumberPurpose.md) |  | [optional] 
**country** | **str** | Country calling codes defined by ITU-T recommendations E.123 and E.164, such as &#39;+1&#39; for United States and Canada, see [List_of_country_calling_codes](https://en.wikipedia.org/wiki/List_of_country_calling_codes) | [optional] 
**number** | **str** | Telephone subscriber number defined by ITU-T recommendation E.164 | [optional] 
**network** | [**TelephoneNetwork**](TelephoneNetwork.md) |  | [optional] 
**primary** | **bool** | Whether this is the primary and first telephone number to call | [optional] 

## Example

```python
from openapi_client.models.telephone_number import TelephoneNumber

# TODO update the JSON string below
json = "{}"
# create an instance of TelephoneNumber from a JSON string
telephone_number_instance = TelephoneNumber.from_json(json)
# print the JSON string representation of the object
print(TelephoneNumber.to_json())

# convert the object into a dict
telephone_number_dict = telephone_number_instance.to_dict()
# create an instance of TelephoneNumber from a dict
telephone_number_from_dict = TelephoneNumber.from_dict(telephone_number_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


