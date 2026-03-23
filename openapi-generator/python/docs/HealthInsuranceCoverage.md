# HealthInsuranceCoverage

Used on Form 1095-A Part III

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**enrollment_premium** | **float** | Monthly enrollment premiums | [optional] 
**slcsp_premium** | **float** | Monthly second lowest cost silver plan (SLCSP) premium | [optional] 
**advance_premium_tax_credit_payment** | **float** | Monthly advance payment of premium tax credit | [optional] 
**month** | [**CoverageMonth**](CoverageMonth.md) |  | [optional] 

## Example

```python
from openapi_client.models.health_insurance_coverage import HealthInsuranceCoverage

# TODO update the JSON string below
json = "{}"
# create an instance of HealthInsuranceCoverage from a JSON string
health_insurance_coverage_instance = HealthInsuranceCoverage.from_json(json)
# print the JSON string representation of the object
print(HealthInsuranceCoverage.to_json())

# convert the object into a dict
health_insurance_coverage_dict = health_insurance_coverage_instance.to_dict()
# create an instance of HealthInsuranceCoverage from a dict
health_insurance_coverage_from_dict = HealthInsuranceCoverage.from_dict(health_insurance_coverage_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


