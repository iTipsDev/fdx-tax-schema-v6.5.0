

# Tax1099Da

Digital Asset Proceeds From Broker Transactions, from FILER (1st-2nd boxes as issuer) to RECIPIENT (3rd-6th boxes). If reported on Form 1099-B, use Tax1099B and SecurityDetail instead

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
|**digitalAssetDetails** | [**List&lt;DigitalAssetDetail&gt;**](DigitalAssetDetail.md) | Boxes 1-16, Digital Asset details |  [optional] |
|**secondTinNotice** | **Boolean** | Second TIN Notice |  [optional] |
|**federalTaxWithheld** | **BigDecimal** | Box 4, Total federal income tax withheld across all transactions |  [optional] |
|**stateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 14-16, Total state and Local tax withholdings across all transactions |  [optional] |



