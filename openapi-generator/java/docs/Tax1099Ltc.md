

# Tax1099Ltc

Long-Term Care and Accelerated Death Benefits, from PAYER (1st-2nd boxes as issuer) to POLICY HOLDER (3rd-4th boxes as recipient)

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
|**ltcBenefits** | **BigDecimal** | Box 1, Gross long-term care benefits paid |  [optional] |
|**deathBenefits** | **BigDecimal** | Box 2, Accelerated death benefits paid |  [optional] |
|**perDiem** | **Boolean** | Box 3, Per diem |  [optional] |
|**reimbursedAmount** | **Boolean** | Box 3, Reimbursed amount |  [optional] |
|**insuredId** | **String** | INSURED&#39;S taxpayer identification no. |  [optional] |
|**insuredNameAddress** | [**NameAddress**](NameAddress.md) |  |  [optional] |
|**qualifiedContract** | **Boolean** | Box 4, Qualified contract |  [optional] |
|**chronicallyIll** | **Boolean** | Box 5, Chronically ill |  [optional] |
|**terminallyIll** | **Boolean** | Box 5, Terminally ill |  [optional] |
|**dateCertified** | **LocalDate** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) |  [optional] |



