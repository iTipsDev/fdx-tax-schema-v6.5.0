# TaxStatementList

Tax statement list containing one or more tax statements

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**statements** | [**List[TaxStatement]**](TaxStatement.md) | The list of tax statements | [optional] 

## Example

```python
from openapi_client.models.tax_statement_list import TaxStatementList

# TODO update the JSON string below
json = "{}"
# create an instance of TaxStatementList from a JSON string
tax_statement_list_instance = TaxStatementList.from_json(json)
# print the JSON string representation of the object
print(TaxStatementList.to_json())

# convert the object into a dict
tax_statement_list_dict = tax_statement_list_instance.to_dict()
# create an instance of TaxStatementList from a dict
tax_statement_list_from_dict = TaxStatementList.from_dict(tax_statement_list_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


