

# Tax1099ConsolidatedStatement

Various tax-related items reported on consolidated brokerage or mutual fund statements not on the base 1099 forms. The component 1099 forms are delivered as their own Tax1099Xxx entities as usual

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
|**marginInterestPaid** | **BigDecimal** | Interest paid on margin account |  [optional] |
|**paymentInLieuPaid** | **BigDecimal** | Payment in lieu of dividends paid |  [optional] |
|**advisorFeesPaid** | **BigDecimal** | Advisor fees paid |  [optional] |
|**otherFeesPaid** | **BigDecimal** | Other fees paid |  [optional] |
|**corporateBondInterestPaid** | **BigDecimal** | Accrued Interest Paid offset to form 1099-INT box 1, Corporate bond interest income |  [optional] |
|**usBondInterestPaid** | **BigDecimal** | Accrued Interest Paid offset to form 1099-INT box 3, accrued U.S. Treasury Notes and Bonds interest income |  [optional] |
|**taxExemptInterestPaid** | **BigDecimal** | Accrued Interest Paid offset to form 1099-INT box 8, tax exempt interest income from municipal bonds |  [optional] |
|**specifiedPabInterestPaid** | **BigDecimal** | Accrued Interest Paid offset to form 1099-INT box 9, tax exempt interest income from Private Activity Bonds |  [optional] |



