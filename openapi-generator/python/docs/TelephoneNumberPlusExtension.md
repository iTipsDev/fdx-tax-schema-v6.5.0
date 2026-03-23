# TelephoneNumberPlusExtension

A telephone number that can contain optional text for an arbitrary length telephone extension number

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**type** | [**TelephoneNumberPurpose**](TelephoneNumberPurpose.md) |  | [optional] 
**country** | **str** | Country calling codes defined by ITU-T recommendations E.123 and E.164, such as &#39;+1&#39; for United States and Canada, see [List_of_country_calling_codes](https://en.wikipedia.org/wiki/List_of_country_calling_codes) | [optional] 
**number** | **str** | Telephone subscriber number defined by ITU-T recommendation E.164 | [optional] 
**network** | [**TelephoneNetwork**](TelephoneNetwork.md) |  | [optional] 
**primary** | **bool** | Whether this is the primary and first telephone number to call | [optional] 
**extension** | **str** | An arbitrary length telephone number extension | [optional] 

## Example

```python
from openapi_client.models.telephone_number_plus_extension import TelephoneNumberPlusExtension

# TODO update the JSON string below
json = "{}"
# create an instance of TelephoneNumberPlusExtension from a JSON string
telephone_number_plus_extension_instance = TelephoneNumberPlusExtension.from_json(json)
# print the JSON string representation of the object
print(TelephoneNumberPlusExtension.to_json())

# convert the object into a dict
telephone_number_plus_extension_dict = telephone_number_plus_extension_instance.to_dict()
# create an instance of TelephoneNumberPlusExtension from a dict
telephone_number_plus_extension_from_dict = TelephoneNumberPlusExtension.from_dict(telephone_number_plus_extension_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


