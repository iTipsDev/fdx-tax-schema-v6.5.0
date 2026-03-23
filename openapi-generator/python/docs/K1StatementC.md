# K1StatementC

Form 1065 and 1120-S Schedule K-1 Statement C, Qualified Business Income (QBI) Pass-Through Entity Reporting, Patrons of Specified Agricultural and Horticultural Coooperatives. Partnership and Partner information for Statement C is found on the Schedule K-1

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**qbi_items** | [**List[K1StatementCQbiItems]**](K1StatementCQbiItems.md) | Qualified Business Income (QBI) items allocable to qualified payments subject to partner-specific determinations | [optional] 
**section199_ag_deduction** | **float** | Section 199A(g) deduction | [optional] 
**self_employed_health_insurance** | **float** | Self-employed health insurance deduction allocable to Qualified Business Income (QBI) | [optional] 
**self_employed_retirement** | **float** | Self-employed retirement deduction allocable to Qualified Business Income (QBI) | [optional] 

## Example

```python
from openapi_client.models.k1_statement_c import K1StatementC

# TODO update the JSON string below
json = "{}"
# create an instance of K1StatementC from a JSON string
k1_statement_c_instance = K1StatementC.from_json(json)
# print the JSON string representation of the object
print(K1StatementC.to_json())

# convert the object into a dict
k1_statement_c_dict = k1_statement_c_instance.to_dict()
# create an instance of K1StatementC from a dict
k1_statement_c_from_dict = K1StatementC.from_dict(k1_statement_c_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


