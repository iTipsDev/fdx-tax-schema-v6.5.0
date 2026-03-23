# TaxRefundDirectDeposit

IRS Form 8888 Direct Deposit Information

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**institution_name** | **str** | Name of institution | [optional] 
**rtn** | **str** | Routing transit number | [optional] 
**account_number** | **str** | Account number | [optional] 
**account_nick_name** | **str** | Account nickname | [optional] 

## Example

```python
from openapi_client.models.tax_refund_direct_deposit import TaxRefundDirectDeposit

# TODO update the JSON string below
json = "{}"
# create an instance of TaxRefundDirectDeposit from a JSON string
tax_refund_direct_deposit_instance = TaxRefundDirectDeposit.from_json(json)
# print the JSON string representation of the object
print(TaxRefundDirectDeposit.to_json())

# convert the object into a dict
tax_refund_direct_deposit_dict = tax_refund_direct_deposit_instance.to_dict()
# create an instance of TaxRefundDirectDeposit from a dict
tax_refund_direct_deposit_from_dict = TaxRefundDirectDeposit.from_dict(tax_refund_direct_deposit_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


