

# Tax1099Int

Interest Income, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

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
|**foreignAccountTaxCompliance** | **Boolean** | FATCA filing requirement |  [optional] |
|**accountNumber** | **String** | Account number |  [optional] |
|**payerRtn** | **String** | Payer&#39;s RTN |  [optional] |
|**interestIncome** | **BigDecimal** | Box 1, Interest income |  [optional] |
|**earlyWithdrawalPenalty** | **BigDecimal** | Box 2, Early withdrawal penalty |  [optional] |
|**usBondInterest** | **BigDecimal** | Box 3, Interest on U.S. Savings Bonds and Treasury obligations |  [optional] |
|**federalTaxWithheld** | **BigDecimal** | Box 4, Federal income tax withheld |  [optional] |
|**investmentExpenses** | **BigDecimal** | Box 5, Investment expenses |  [optional] |
|**foreignTaxPaid** | **BigDecimal** | Box 6, Foreign tax paid |  [optional] |
|**foreignCountry** | **String** | Box 7, Foreign country or U.S. possession |  [optional] |
|**taxExemptInterest** | **BigDecimal** | Box 8, Tax-exempt interest |  [optional] |
|**specifiedPabInterest** | **BigDecimal** | Box 9, Specified private activity bond interest |  [optional] |
|**marketDiscount** | **BigDecimal** | Box 10, Market discount |  [optional] |
|**bondPremium** | **BigDecimal** | Box 11, Bond premium |  [optional] |
|**usBondPremium** | **BigDecimal** | Box 12, Bond premium on Treasury obligations |  [optional] |
|**taxExemptBondPremium** | **BigDecimal** | Box 13, Bond premium on tax-exempt bond |  [optional] |
|**cusipNumber** | **String** | Box 14, Tax-exempt bond CUSIP no. |  [optional] |
|**stateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 15-17, State and Local tax withholding |  [optional] |
|**foreignIncomes** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Supplemental foreign income amount information (description is country) |  [optional] |
|**stateTaxExemptIncome** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Supplemental tax-exempt income by state (description is state) |  [optional] |
|**secondTinNotice** | **Boolean** | Second TIN Notice |  [optional] |



