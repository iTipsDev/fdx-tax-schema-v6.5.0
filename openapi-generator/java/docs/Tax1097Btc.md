

# Tax1097Btc

Bond Tax Credit, from FORM 1097-BTC ISSUER (1st-2nd boxes) to RECIPIENT (3rd-6th boxes)

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**taxYear** | **Integer** | The four-digit year for which a tax form applies. FDX Tax data API was completed with v3.0 in fall of 2018 |  [optional] |
|**corrected** | **Boolean** | True to indicate this is a corrected tax form |  [optional] |
|**accountId** | **String** | Value for a unique identifier |  [optional] |
|**taxFormId** | **String** | Value for a unique identifier |  [optional] |
|**taxFormDate** | **LocalDate** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) |  [optional] |
|**additionalInformation** | **String** | Additional explanation text or content about this tax form |  [optional] |
|**taxFormType** | **TaxFormType** |  |  [optional] |
|**issuer** | [**TaxParty**](TaxParty.md) |  |  [optional] |
|**recipient** | [**TaxParty**](TaxParty.md) |  |  [optional] |
|**attributes** | [**List&lt;TaxFormAttribute&gt;**](TaxFormAttribute.md) | Additional attributes for this tax form when defined fields are not available. Some specific additional attributes already defined by providers: Fields required by [IRS FIRE](https://www.irs.gov/e-file-providers/filing-information-returns-electronically-fire): Name Control, Type of Identification Number (EIN, SSN, ITIN, ATIN). (ATIN is tax ID number for pending adoptions.) Tax form provider field for taxpayer notification: Recipient Email Address. |  [optional] |
|**error** | [**Error**](Error.md) |  |  [optional] |
|**links** | **HateoasLinks** |  |  [optional] |
|**filingForCredit** | **Boolean** | Form 1097-BTC issuer is: Issuer of bond or its agent filing current year Form 1097-BTC for credit being reported |  [optional] |
|**asNominee** | **Boolean** | Form 1097-BTC issuer is: An entity or a person that received or should have received a current year Form 1097-BTC and is distributing part or all of that credit to others |  [optional] |
|**total** | **BigDecimal** | Box 1, Total |  [optional] |
|**bondCode** | **String** | Box 2a, Code |  [optional] |
|**uniqueId** | **String** | Box 2b, Unique Identifier |  [optional] |
|**bondType** | **String** | Box 3, Bond type |  [optional] |
|**amounts** | [**List&lt;MonthAmount&gt;**](MonthAmount.md) | Box 5, Amounts by month |  [optional] |
|**comments** | **String** | Box 6, Comments |  [optional] |



