# OfferOfHealthInsuranceCoverage

Health insurance coverage offer for part II of IRS Form 1095-C

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**coverage_code** | **str** | Offer of Coverage (enter required code) | [optional] 
**required_contribution** | **float** | Employee required contribution | [optional] 
**section4980_h_code** | **str** | Section 4980H Safe Harbor and Other Relief (enter code) | [optional] 
**postal_code** | **str** | Box 17, ZIP Code | [optional] 
**month** | [**CoverageMonth**](CoverageMonth.md) |  | [optional] 

## Example

```python
from openapi_client.models.offer_of_health_insurance_coverage import OfferOfHealthInsuranceCoverage

# TODO update the JSON string below
json = "{}"
# create an instance of OfferOfHealthInsuranceCoverage from a JSON string
offer_of_health_insurance_coverage_instance = OfferOfHealthInsuranceCoverage.from_json(json)
# print the JSON string representation of the object
print(OfferOfHealthInsuranceCoverage.to_json())

# convert the object into a dict
offer_of_health_insurance_coverage_dict = offer_of_health_insurance_coverage_instance.to_dict()
# create an instance of OfferOfHealthInsuranceCoverage from a dict
offer_of_health_insurance_coverage_from_dict = OfferOfHealthInsuranceCoverage.from_dict(offer_of_health_insurance_coverage_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


