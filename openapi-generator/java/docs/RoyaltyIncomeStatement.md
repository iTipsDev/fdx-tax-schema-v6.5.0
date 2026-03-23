

# RoyaltyIncomeStatement

Royalty Income Statement for IRS Form 1040 Schedule E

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
|**propertyAddress** | [**Address**](Address.md) |  |  [optional] |
|**royalties** | **BigDecimal** | Box 3, Royalties received |  [optional] |
|**advertising** | **BigDecimal** | Box 5, Advertising |  [optional] |
|**auto** | **BigDecimal** | Box 6, Auto and travel |  [optional] |
|**cleaning** | **BigDecimal** | Box 7, Cleaning and maintenance |  [optional] |
|**commissions** | **BigDecimal** | Box 8, Commissions |  [optional] |
|**insurance** | **BigDecimal** | Box 9, Insurance |  [optional] |
|**legal** | **BigDecimal** | Box 10, Legal and other professional fees |  [optional] |
|**managementFees** | **BigDecimal** | Box 11, Management fees |  [optional] |
|**mortgageInterest** | **BigDecimal** | Box 12, Mortgage interest paid to banks, etc. |  [optional] |
|**otherInterest** | **BigDecimal** | Box 13, Other interest |  [optional] |
|**repairs** | **BigDecimal** | Box 14, Repairs |  [optional] |
|**supplies** | **BigDecimal** | Box 15, Supplies |  [optional] |
|**taxes** | **BigDecimal** | Box 16, Taxes |  [optional] |
|**utilities** | **BigDecimal** | Box 17, Utilities |  [optional] |
|**depletionExpense** | **BigDecimal** | Box 18, Depletion |  [optional] |
|**otherExpenses** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 19, Other expenses |  [optional] |
|**capitalExpenditures** | [**List&lt;DateAmount&gt;**](DateAmount.md) | Capital expenditures, for use in calculating Depreciation |  [optional] |



