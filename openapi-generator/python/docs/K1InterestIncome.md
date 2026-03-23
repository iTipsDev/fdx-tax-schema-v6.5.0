# K1InterestIncome

Form 1065 and 1120-S Schedule K-1 supplemental interest income information

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**us_treasury_interest** | **float** | Portion of interest income from US Treasury obligations | [optional] 
**us_treasury_dividend** | **float** | Portion of dividend income from US Treasury obligations | [optional] 
**tax_exempt_state_interest** | **float** | Portion of municipal bond interest income which is tax exempt from taxpayer&#39;s State | [optional] 
**private_activity_bond_interest** | **float** | Private activity bond interest | [optional] 

## Example

```python
from openapi_client.models.k1_interest_income import K1InterestIncome

# TODO update the JSON string below
json = "{}"
# create an instance of K1InterestIncome from a JSON string
k1_interest_income_instance = K1InterestIncome.from_json(json)
# print the JSON string representation of the object
print(K1InterestIncome.to_json())

# convert the object into a dict
k1_interest_income_dict = k1_interest_income_instance.to_dict()
# create an instance of K1InterestIncome from a dict
k1_interest_income_from_dict = K1InterestIncome.from_dict(k1_interest_income_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


