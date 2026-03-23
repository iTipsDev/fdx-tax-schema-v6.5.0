

# DateAmount

Date, description, and amount. When used in 1098-Q, description is optional

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**date** | **LocalDate** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) |  [optional] |
|**description** | **String** | Description of amount. When used in 1098-Q, may use MonthAbbreviation |  [optional] |
|**amount** | **BigDecimal** | Amount of payment or receipt. When used in 1098-Q, monthly total |  [optional] |



