# BasicAuthForQR

Tax form credentials container for QR Code purposes

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**basic_auth** | [**BasicAuthCredentials**](BasicAuthCredentials.md) |  | [optional] 
**version** | [**FdxVersion**](FdxVersion.md) |  | [optional] 
**software_id** | **str** | The FDX registration ID of company or software generating this tax data | [optional] 

## Example

```python
from openapi_client.models.basic_auth_for_qr import BasicAuthForQR

# TODO update the JSON string below
json = "{}"
# create an instance of BasicAuthForQR from a JSON string
basic_auth_for_qr_instance = BasicAuthForQR.from_json(json)
# print the JSON string representation of the object
print(BasicAuthForQR.to_json())

# convert the object into a dict
basic_auth_for_qr_dict = basic_auth_for_qr_instance.to_dict()
# create an instance of BasicAuthForQR from a dict
basic_auth_for_qr_from_dict = BasicAuthForQR.from_dict(basic_auth_for_qr_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


