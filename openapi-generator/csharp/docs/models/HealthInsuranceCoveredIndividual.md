# Org.OpenAPITools.Model.HealthInsuranceCoveredIndividual
Used on Form 1095-B Part IV and Form 1095-C Part III

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Name** | [**IndividualName**](IndividualName.md) |  | [optional] 
**Tin** | **string** | Social security number or other TIN | [optional] 
**DateOfBirth** | **DateOnly** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**CoveredAll12Months** | **bool** | Covered all 12 months | [optional] 
**CoveredMonths** | [**List&lt;MonthAbbreviation&gt;**](MonthAbbreviation.md) | Months covered | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

