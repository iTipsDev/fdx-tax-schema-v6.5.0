# TaxFormAttribute

An additional tax form attribute for use when a defined field is not available

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | **str** | Name of attribute | [optional] 
**value** | **str** | Value of attribute | [optional] 
**box_number** | **str** | Box number on a tax form, if any | [optional] 
**code** | **str** | Tax form code for the given box number, if any | [optional] 

## Example

```python
from openapi_client.models.tax_form_attribute import TaxFormAttribute

# TODO update the JSON string below
json = "{}"
# create an instance of TaxFormAttribute from a JSON string
tax_form_attribute_instance = TaxFormAttribute.from_json(json)
# print the JSON string representation of the object
print(TaxFormAttribute.to_json())

# convert the object into a dict
tax_form_attribute_dict = tax_form_attribute_instance.to_dict()
# create an instance of TaxFormAttribute from a dict
tax_form_attribute_from_dict = TaxFormAttribute.from_dict(tax_form_attribute_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


