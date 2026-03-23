

# Tax1099Misc

Miscellaneous Income, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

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
|**rents** | **BigDecimal** | Box 1, Rents |  [optional] |
|**royalties** | **BigDecimal** | Box 2, Royalties |  [optional] |
|**otherIncome** | **BigDecimal** | Box 3, Other income |  [optional] |
|**federalTaxWithheld** | **BigDecimal** | Box 4, Federal income tax withheld |  [optional] |
|**fishingBoatProceeds** | **BigDecimal** | Box 5, Fishing boat proceeds |  [optional] |
|**medicalHealthPayment** | **BigDecimal** | Box 6, Medical and health care payments |  [optional] |
|**payerDirectSales** | **Boolean** | Box 7, Payer made direct sales of $5,000 or more of consumer products to a buyer (recipient) for resale |  [optional] |
|**substitutePayments** | **BigDecimal** | Box 8, Substitute payments in lieu of dividends or interest |  [optional] |
|**cropInsurance** | **BigDecimal** | Box 9, Crop insurance proceeds |  [optional] |
|**secondTinNotice** | **Boolean** | Second TIN Notice |  [optional] |
|**grossAttorney** | **BigDecimal** | Box 10, Gross proceeds paid to an attorney |  [optional] |
|**fishPurchased** | **BigDecimal** | Box 11, Fish purchased for resale |  [optional] |
|**section409ADeferrals** | **BigDecimal** | Box 12, Section 409A deferrals |  [optional] |
|**foreignAccountTaxCompliance** | **Boolean** | Box 13, FATCA filing requirement |  [optional] |
|**excessGolden** | **BigDecimal** | Box 14, Excess golden parachute payments. Moved to 1099-NEC Box 3 for tax year 2025 |  [optional] |
|**nonQualifiedDeferredCompensation** | **BigDecimal** | Box 15, Nonqualified Deferred Compensation |  [optional] |
|**stateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 16-18, State and Local tax withholding |  [optional] |



