

# Tax1099Patr

Taxable Distributions Received From Cooperatives, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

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
|**patronageDividends** | **BigDecimal** | Box 1, Patronage dividends |  [optional] |
|**nonpatronageDistributions** | **BigDecimal** | Box 2, Nonpatronage distributions |  [optional] |
|**perUnitRetainAllocations** | **BigDecimal** | Box 3, Per-unit retain allocations |  [optional] |
|**federalTaxWithheld** | **BigDecimal** | Box 4, Federal income tax withheld |  [optional] |
|**redemption** | **BigDecimal** | Box 5, Redemption of nonqualified notices and retain allocations |  [optional] |
|**section199Deduction** | **BigDecimal** | Box 6, Section 199A(g) deduction |  [optional] |
|**qualifiedPayments** | **BigDecimal** | Box 7, Qualified payments |  [optional] |
|**section199QualifiedItems** | **BigDecimal** | Box 8, Section 199A(a) qualified items |  [optional] |
|**section199SstbItems** | **BigDecimal** | Box 9, Section 199A(a) SSTB (Specified Service Trade or Business) items |  [optional] |
|**investmentCredit** | **BigDecimal** | Box 10, Investment credit |  [optional] |
|**workOpportunityCredit** | **BigDecimal** | Box 11, Work opportunity credit |  [optional] |
|**otherCreditsAndDeductions** | **BigDecimal** | Box 12, Other credits and deductions |  [optional] |
|**specifiedCoop** | **Boolean** | Box 13, Specified Cooperative |  [optional] |
|**stateAndLocal** | [**StateAndLocalTaxWithholding**](StateAndLocalTaxWithholding.md) |  |  [optional] |
|**secondTinNotice** | **Boolean** | Second TIN Notice |  [optional] |



