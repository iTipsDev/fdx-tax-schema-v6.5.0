# K1OtherIncome

Supplemental other income information for Form 1065 Schedule K-1 box 11 code F and 1120-S Schedule K-1 box 10 code I

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**remic_taxable_income** | **float** | Real Estate Mortgage Investment Conduit (REMIC) taxable income (loss) included in 1065 K-1 box 11 code A or 1120-S K-1 box 10 code A | [optional] 
**remic_excess_inclusion** | **float** | Real Estate Mortgage Investment Conduit (REMIC) excess inclusion included in 1065 K-1 box 11 code A or 1120-S K-1 box 10 code A | [optional] 
**remic_section212** | **float** | Real Estate Mortgage Investment Conduit (REMIC) section 212 expenses included in 1065 K-1 box 11 code A or 1120-S K-1 box 10 code A | [optional] 
**recoveries** | **float** | Recoveries of tax benefit items | [optional] 
**gambling_winnings** | **float** | Gambling winnings included in 1065 K-1 box 11 code F or 1120-S K-1 box 10 code I | [optional] 
**gambling_losses** | **float** | Gambling losses included in 1065 K-1 box 11 code F or 1120-S K-1 box 10 code I | [optional] 
**section751b** | **float** | Section 751(b) receivables, inventory | [optional] 
**specially_allocated_ordinary** | **float** | Specially allocated ordinary gain (loss) included in 1065 K-1 box 11 code F or 1120-S K-1 box 10 code I | [optional] 
**specially_allocated_short_term** | **float** | Specially allocated net short-term capital gain (loss) included in 1065 K-1 box 11 code F or 1120-S K-1 box 10 code I | [optional] 
**specially_allocated_long_term** | **float** | Specially allocated net long-term capital gain (loss) included in 1065 K-1 box 11 code F or 1120-S K-1 box 10 code I | [optional] 
**specially_allocated28_percent** | **float** | Specially allocated 28% rate included in net long-term gain (loss) included in 1065 K-1 box 11 code F or 1120-S K-1 box 10 code I | [optional] 

## Example

```python
from openapi_client.models.k1_other_income import K1OtherIncome

# TODO update the JSON string below
json = "{}"
# create an instance of K1OtherIncome from a JSON string
k1_other_income_instance = K1OtherIncome.from_json(json)
# print the JSON string representation of the object
print(K1OtherIncome.to_json())

# convert the object into a dict
k1_other_income_dict = k1_other_income_instance.to_dict()
# create an instance of K1OtherIncome from a dict
k1_other_income_from_dict = K1OtherIncome.from_dict(k1_other_income_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


