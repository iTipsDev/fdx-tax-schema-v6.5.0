# HealthInsuranceMarketplaceCoveredIndividual

Used on Form 1095-A Part II

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | **str** | Covered individual name | [optional] 
**tin** | **str** | Covered individual SSN | [optional] 
**date_of_birth** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**policy_start_date** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**policy_termination_date** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 

## Example

```python
from openapi_client.models.health_insurance_marketplace_covered_individual import HealthInsuranceMarketplaceCoveredIndividual

# TODO update the JSON string below
json = "{}"
# create an instance of HealthInsuranceMarketplaceCoveredIndividual from a JSON string
health_insurance_marketplace_covered_individual_instance = HealthInsuranceMarketplaceCoveredIndividual.from_json(json)
# print the JSON string representation of the object
print(HealthInsuranceMarketplaceCoveredIndividual.to_json())

# convert the object into a dict
health_insurance_marketplace_covered_individual_dict = health_insurance_marketplace_covered_individual_instance.to_dict()
# create an instance of HealthInsuranceMarketplaceCoveredIndividual from a dict
health_insurance_marketplace_covered_individual_from_dict = HealthInsuranceMarketplaceCoveredIndividual.from_dict(health_insurance_marketplace_covered_individual_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


