# LocalTaxWithholding

Income in a locality and its tax withholding

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**tax_withheld** | **float** | Amount of local income tax withheld | [optional] 
**locality_name** | **str** | Locality name | [optional] 
**income** | **float** | Income amount for local tax purposes | [optional] 

## Example

```python
from openapi_client.models.local_tax_withholding import LocalTaxWithholding

# TODO update the JSON string below
json = "{}"
# create an instance of LocalTaxWithholding from a JSON string
local_tax_withholding_instance = LocalTaxWithholding.from_json(json)
# print the JSON string representation of the object
print(LocalTaxWithholding.to_json())

# convert the object into a dict
local_tax_withholding_dict = local_tax_withholding_instance.to_dict()
# create an instance of LocalTaxWithholding from a dict
local_tax_withholding_from_dict = LocalTaxWithholding.from_dict(local_tax_withholding_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


