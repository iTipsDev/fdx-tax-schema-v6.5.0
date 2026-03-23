

# HealthInsuranceCoveredIndividual

Used on Form 1095-B Part IV and Form 1095-C Part III

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | [**IndividualName**](IndividualName.md) |  |  [optional] |
|**tin** | **String** | Social security number or other TIN |  [optional] |
|**dateOfBirth** | **LocalDate** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) |  [optional] |
|**coveredAll12Months** | **Boolean** | Covered all 12 months |  [optional] |
|**coveredMonths** | **List&lt;MonthAbbreviation&gt;** | Months covered |  [optional] |



