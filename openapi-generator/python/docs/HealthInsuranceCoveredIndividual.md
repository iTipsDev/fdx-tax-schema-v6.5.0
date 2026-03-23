# HealthInsuranceCoveredIndividual

Used on Form 1095-B Part IV and Form 1095-C Part III

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | [**IndividualName**](IndividualName.md) |  | [optional] 
**tin** | **str** | Social security number or other TIN | [optional] 
**date_of_birth** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**covered_all12_months** | **bool** | Covered all 12 months | [optional] 
**covered_months** | [**List[MonthAbbreviation]**](MonthAbbreviation.md) | Months covered | [optional] 

## Example

```python
from openapi_client.models.health_insurance_covered_individual import HealthInsuranceCoveredIndividual

# TODO update the JSON string below
json = "{}"
# create an instance of HealthInsuranceCoveredIndividual from a JSON string
health_insurance_covered_individual_instance = HealthInsuranceCoveredIndividual.from_json(json)
# print the JSON string representation of the object
print(HealthInsuranceCoveredIndividual.to_json())

# convert the object into a dict
health_insurance_covered_individual_dict = health_insurance_covered_individual_instance.to_dict()
# create an instance of HealthInsuranceCoveredIndividual from a dict
health_insurance_covered_individual_from_dict = HealthInsuranceCoveredIndividual.from_dict(health_insurance_covered_individual_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


