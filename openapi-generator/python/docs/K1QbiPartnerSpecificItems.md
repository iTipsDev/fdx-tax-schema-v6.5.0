# K1QbiPartnerSpecificItems

Form 1065 and 1120-S Schedule K-1 Statement A items for Qualified Business Income (QBI) or Publicly Traded Partnership (PTP) or Statement C items allocable to qualified payments for Qualified Business Income (QBI) subject to partner-specific determinations

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**business_description** | **str** | Business description | [optional] 
**publicly_traded_partnership** | **bool** | Publicly Traded Partnership (PTP) checkbox | [optional] 
**aggregated** | **bool** | Aggregated checkbox | [optional] 
**specified_service_business** | **bool** | Specified Service Trade or Business (SSTB) checkbox | [optional] 
**ordinary_income** | **float** | Ordinary business income (loss) | [optional] 
**rental_income** | **float** | Rental income (loss) | [optional] 
**royalty_income** | **float** | Royalty income (loss) | [optional] 
**section1231_gain** | **float** | Section 1231 gain (loss) | [optional] 
**other_income** | **float** | Other income (loss) | [optional] 
**section179_deduction** | **float** | Section 179 deduction | [optional] 
**other_deductions** | **float** | Other deductions | [optional] 

## Example

```python
from openapi_client.models.k1_qbi_partner_specific_items import K1QbiPartnerSpecificItems

# TODO update the JSON string below
json = "{}"
# create an instance of K1QbiPartnerSpecificItems from a JSON string
k1_qbi_partner_specific_items_instance = K1QbiPartnerSpecificItems.from_json(json)
# print the JSON string representation of the object
print(K1QbiPartnerSpecificItems.to_json())

# convert the object into a dict
k1_qbi_partner_specific_items_dict = k1_qbi_partner_specific_items_instance.to_dict()
# create an instance of K1QbiPartnerSpecificItems from a dict
k1_qbi_partner_specific_items_from_dict = K1QbiPartnerSpecificItems.from_dict(k1_qbi_partner_specific_items_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


