

# Tax1099Div

Dividends and Distributions, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-6th boxes)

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
|**accountNumber** | **String** | Account number |  [optional] |
|**ordinaryDividends** | **BigDecimal** | Box 1a, Total ordinary dividends |  [optional] |
|**qualifiedDividends** | **BigDecimal** | Box 1b, Qualified dividends |  [optional] |
|**totalCapitalGain** | **BigDecimal** | Box 2a, Total capital gain distributions |  [optional] |
|**unrecaptured1250Gain** | **BigDecimal** | Box 2b, Unrecaptured Section 1250 gain |  [optional] |
|**section1202Gain** | **BigDecimal** | Box 2c, Section 1202 gain |  [optional] |
|**collectiblesGain** | **BigDecimal** | Box 2d, Collectibles (28%) gain |  [optional] |
|**section897Dividends** | **BigDecimal** | Box 2e, Section 897 ordinary dividends |  [optional] |
|**section897CapitalGain** | **BigDecimal** | Box 2f, Section 897 capital gain |  [optional] |
|**nonTaxableDistribution** | **BigDecimal** | Box 3, Nondividend distributions |  [optional] |
|**federalTaxWithheld** | **BigDecimal** | Box 4, Federal income tax withheld |  [optional] |
|**section199ADividends** | **BigDecimal** | Box 5, Section 199A dividends |  [optional] |
|**investmentExpenses** | **BigDecimal** | Box 6, Investment expenses |  [optional] |
|**foreignTaxPaid** | **BigDecimal** | Box 7, Foreign tax paid |  [optional] |
|**foreignCountry** | **String** | Box 8, Foreign country or U.S. possession |  [optional] |
|**cashLiquidation** | **BigDecimal** | Box 9, Cash liquidation distributions |  [optional] |
|**nonCashLiquidation** | **BigDecimal** | Box 10, Noncash liquidation distributions |  [optional] |
|**foreignAccountTaxCompliance** | **Boolean** | Box 11, FATCA filing requirement |  [optional] |
|**taxExemptInterestDividend** | **BigDecimal** | Box 12, Exempt-interest dividends |  [optional] |
|**specifiedPabInterestDividend** | **BigDecimal** | Box 13, Specified private activity bond interest dividends |  [optional] |
|**stateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 14-16, State and Local tax withholding |  [optional] |
|**foreignIncomes** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Foreign income information |  [optional] |
|**stateTaxExemptIncomes** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Tax exempt income state information |  [optional] |
|**secondTinNotice** | **Boolean** | Second TIN Notice |  [optional] |



