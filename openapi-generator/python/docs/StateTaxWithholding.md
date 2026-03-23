# StateTaxWithholding

Income in a state and its tax withholding

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**tax_withheld** | **float** | Amount of state income tax withheld | [optional] 
**tax_id** | **str** | Filer&#39;s state tax id | [optional] 
**income** | **float** | Income amount for state tax purposes | [optional] 

## Example

```python
from openapi_client.models.state_tax_withholding import StateTaxWithholding

# TODO update the JSON string below
json = "{}"
# create an instance of StateTaxWithholding from a JSON string
state_tax_withholding_instance = StateTaxWithholding.from_json(json)
# print the JSON string representation of the object
print(StateTaxWithholding.to_json())

# convert the object into a dict
state_tax_withholding_dict = state_tax_withholding_instance.to_dict()
# create an instance of StateTaxWithholding from a dict
state_tax_withholding_from_dict = StateTaxWithholding.from_dict(state_tax_withholding_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


