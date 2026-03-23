

# Tax1099Oid

Original Issue Discount, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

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
|**originalIssueDiscount** | **BigDecimal** | Box 1, Original issue discount |  [optional] |
|**otherPeriodicInterest** | **BigDecimal** | Box 2, Other periodic interest |  [optional] |
|**earlyWithdrawalPenalty** | **BigDecimal** | Box 3, Early withdrawal penalty |  [optional] |
|**federalTaxWithheld** | **BigDecimal** | Box 4, Federal income tax withheld |  [optional] |
|**marketDiscount** | **BigDecimal** | Box 5, Market discount |  [optional] |
|**acquisitionPremium** | **BigDecimal** | Box 6, Acquisition premium |  [optional] |
|**oidDescription** | **String** | Box 7, Description |  [optional] |
|**discountOnTreasuryObligations** | **BigDecimal** | Box 8, Original issue discount on U.S. Treasury obligations |  [optional] |
|**investmentExpenses** | **BigDecimal** | Box 9, Investment expenses |  [optional] |
|**bondPremium** | **BigDecimal** | Box 10, Bond premium |  [optional] |
|**taxExemptOid** | **BigDecimal** | Box 11, Tax-exempt OID |  [optional] |
|**stateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 12-14, State and Local tax withheld |  [optional] |
|**stateExemptOid** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Supplemental: State name and tax-exempt OID by state |  [optional] |
|**secondTinNotice** | **Boolean** | Second TIN Notice |  [optional] |



