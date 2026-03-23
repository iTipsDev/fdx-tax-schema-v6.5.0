# TaxStatement

Tax statement containing one or more tax forms

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**tax_year** | **int** | The four-digit year for which a tax form applies. FDX Tax data API was completed with v3.0 in fall of 2018 | [optional] 
**tax_statement_id** | **str** | Value for a unique identifier | [optional] 
**issuer** | [**TaxParty**](TaxParty.md) |  | [optional] 
**recipient** | [**TaxParty**](TaxParty.md) |  | [optional] 
**tax_data_type** | [**TaxDataType**](TaxDataType.md) |  | [optional] 
**forms** | [**List[TaxData]**](TaxData.md) | The list of data contents for all included tax forms, response should include one of &#x60;forms&#x60; or &#x60;pdf&#x60; | [optional] 
**pdf** | **str** | PDF version of the tax statement containing all form pages, binary encoded as Base64, response should include one of &#x60;pdf&#x60; or &#x60;forms&#x60; | [optional] 
**attributes** | [**List[FiAttribute]**](FiAttribute.md) | Additional tax statement attributes that the provider wishes to include | [optional] 

## Example

```python
from openapi_client.models.tax_statement import TaxStatement

# TODO update the JSON string below
json = "{}"
# create an instance of TaxStatement from a JSON string
tax_statement_instance = TaxStatement.from_json(json)
# print the JSON string representation of the object
print(TaxStatement.to_json())

# convert the object into a dict
tax_statement_dict = tax_statement_instance.to_dict()
# create an instance of TaxStatement from a dict
tax_statement_from_dict = TaxStatement.from_dict(tax_statement_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


