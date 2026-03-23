

# TaxW2

Wage and Tax Statement, from Employer (boxes b-c as issuer) to Employee (boxes a, e-f as recipient)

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
|**controlNumber** | **String** | Box d, Control number |  [optional] |
|**wages** | **BigDecimal** | Box 1, Wages, tips, other compensation |  [optional] |
|**federalTaxWithheld** | **BigDecimal** | Box 2, Federal income tax withheld |  [optional] |
|**socialSecurityWages** | **BigDecimal** | Box 3, Social security wages |  [optional] |
|**socialSecurityTaxWithheld** | **BigDecimal** | Box 4, Social security tax withheld |  [optional] |
|**medicareWages** | **BigDecimal** | Box 5, Medicare wages and tips |  [optional] |
|**medicareTaxWithheld** | **BigDecimal** | Box 6, Medicare tax withheld |  [optional] |
|**socialSecurityTips** | **BigDecimal** | Box 7, Social security tips |  [optional] |
|**allocatedTips** | **BigDecimal** | Box 8, Allocated tips |  [optional] |
|**dependentCareBenefit** | **BigDecimal** | Box 10, Dependent care benefits |  [optional] |
|**nonQualifiedPlan** | **BigDecimal** | Box 11, Nonqualified plans |  [optional] |
|**codes** | [**List&lt;CodeAmount&gt;**](CodeAmount.md) | Box 12, Codes and amounts |  [optional] |
|**statutory** | **Boolean** | Box 13, Statutory employee |  [optional] |
|**retirementPlan** | **Boolean** | Box 13, Retirement plan |  [optional] |
|**thirdPartySickPay** | **Boolean** | Box 13, Third-party sick pay |  [optional] |
|**esppQualified** | **BigDecimal** | Employee Stock Purchase Plan Qualified Disposition amount |  [optional] |
|**esppNonQualified** | **BigDecimal** | Employee Stock Purchase Plan Nonqualified Disposition amount |  [optional] |
|**other** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 14, Other descriptions and amounts |  [optional] |
|**stateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 15-20, State and Local tax withholding |  [optional] |



