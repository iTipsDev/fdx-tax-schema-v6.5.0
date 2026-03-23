# BasicAuthCredentials

Tax form credentials container for QR Code purposes

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**tax_year** | **int** | The four-digit year for which a tax form applies. FDX Tax data API was completed with v3.0 in fall of 2018 | [optional] 
**tax_form_type** | [**TaxFormType**](TaxFormType.md) |  | [optional] 
**id** | **str** | Value for a unique identifier | [optional] 
**passcode** | **str** | Value for a unique identifier | [optional] 

## Example

```python
from openapi_client.models.basic_auth_credentials import BasicAuthCredentials

# TODO update the JSON string below
json = "{}"
# create an instance of BasicAuthCredentials from a JSON string
basic_auth_credentials_instance = BasicAuthCredentials.from_json(json)
# print the JSON string representation of the object
print(BasicAuthCredentials.to_json())

# convert the object into a dict
basic_auth_credentials_dict = basic_auth_credentials_instance.to_dict()
# create an instance of BasicAuthCredentials from a dict
basic_auth_credentials_from_dict = BasicAuthCredentials.from_dict(basic_auth_credentials_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


