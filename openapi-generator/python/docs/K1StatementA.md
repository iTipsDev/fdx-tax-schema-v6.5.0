# K1StatementA

Form 1065 and 1120-S Schedule K-1 Statement A, Qualified Business Income (QBI) Pass-Through Entity Reporting. Partnership and Partner information for Statement A is found on the Schedule K-1

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**qbi_items** | [**List[K1StatementAQbiItems]**](K1StatementAQbiItems.md) | Qualified Business Income (QBI) or qualified Publicly Traded Partnership (PTP) items subject to partner-specific determinations | [optional] 
**reit_dividends** | **float** | Qualified Real Estate Investment Trust (REIT) dividends | [optional] 
**self_employed_health_insurance** | **float** | Self-employed health insurance deduction allocable to Qualified Business Income (QBI) | [optional] 
**self_employed_retirement** | **float** | Self-employed retirement deduction allocable to Qualified Business Income (QBI) | [optional] 

## Example

```python
from openapi_client.models.k1_statement_a import K1StatementA

# TODO update the JSON string below
json = "{}"
# create an instance of K1StatementA from a JSON string
k1_statement_a_instance = K1StatementA.from_json(json)
# print the JSON string representation of the object
print(K1StatementA.to_json())

# convert the object into a dict
k1_statement_a_dict = k1_statement_a_instance.to_dict()
# create an instance of K1StatementA from a dict
k1_statement_a_from_dict = K1StatementA.from_dict(k1_statement_a_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


