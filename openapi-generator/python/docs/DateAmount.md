# DateAmount

Date, description, and amount. When used in 1098-Q, description is optional

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**var_date** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**description** | **str** | Description of amount. When used in 1098-Q, may use MonthAbbreviation | [optional] 
**amount** | **float** | Amount of payment or receipt. When used in 1098-Q, monthly total | [optional] 

## Example

```python
from openapi_client.models.date_amount import DateAmount

# TODO update the JSON string below
json = "{}"
# create an instance of DateAmount from a JSON string
date_amount_instance = DateAmount.from_json(json)
# print the JSON string representation of the object
print(DateAmount.to_json())

# convert the object into a dict
date_amount_dict = date_amount_instance.to_dict()
# create an instance of DateAmount from a dict
date_amount_from_dict = DateAmount.from_dict(date_amount_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


