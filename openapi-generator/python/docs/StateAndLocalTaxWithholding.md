# StateAndLocalTaxWithholding

Income in a state and/or locality and its or their tax withholding

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**state_code** | [**StateCode**](StateCode.md) |  | [optional] 
**state** | [**StateTaxWithholding**](StateTaxWithholding.md) |  | [optional] 
**local** | [**LocalTaxWithholding**](LocalTaxWithholding.md) |  | [optional] 

## Example

```python
from openapi_client.models.state_and_local_tax_withholding import StateAndLocalTaxWithholding

# TODO update the JSON string below
json = "{}"
# create an instance of StateAndLocalTaxWithholding from a JSON string
state_and_local_tax_withholding_instance = StateAndLocalTaxWithholding.from_json(json)
# print the JSON string representation of the object
print(StateAndLocalTaxWithholding.to_json())

# convert the object into a dict
state_and_local_tax_withholding_dict = state_and_local_tax_withholding_instance.to_dict()
# create an instance of StateAndLocalTaxWithholding from a dict
state_and_local_tax_withholding_from_dict = StateAndLocalTaxWithholding.from_dict(state_and_local_tax_withholding_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


