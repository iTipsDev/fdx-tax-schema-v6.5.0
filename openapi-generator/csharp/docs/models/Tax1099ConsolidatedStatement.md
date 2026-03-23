# Org.OpenAPITools.Model.Tax1099ConsolidatedStatement
Various tax-related items reported on consolidated brokerage or mutual fund statements not on the base 1099 forms. The component 1099 forms are delivered as their own Tax1099Xxx entities as usual

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**TaxYear** | **int** | The four-digit year for which a tax form applies. FDX Tax data API was completed with v3.0 in fall of 2018 | [optional] 
**Corrected** | **bool** | True to indicate this is a corrected tax form | [optional] 
**AccountId** | **string** | Value for a unique identifier | [optional] 
**TaxFormId** | **string** | Value for a unique identifier | [optional] 
**TaxFormDate** | **DateOnly** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**AdditionalInformation** | **string** | Additional explanation text or content about this tax form | [optional] 
**TaxFormType** | **TaxFormType** |  | [optional] 
**Issuer** | [**TaxParty**](TaxParty.md) |  | [optional] 
**Recipient** | [**TaxParty**](TaxParty.md) |  | [optional] 
**Attributes** | [**List&lt;TaxFormAttribute&gt;**](TaxFormAttribute.md) | Additional attributes for this tax form when defined fields are not available. Some specific additional attributes already defined by providers: Fields required by [IRS FIRE](https://www.irs.gov/e-file-providers/filing-information-returns-electronically-fire): Name Control, Type of Identification Number (EIN, SSN, ITIN, ATIN). (ATIN is tax ID number for pending adoptions.) Tax form provider field for taxpayer notification: Recipient Email Address. | [optional] 
**Error** | [**Error**](Error.md) |  | [optional] 
**Links** | [**HateoasLinks**](HateoasLinks.md) |  | [optional] 
**MarginInterestPaid** | **decimal** | Interest paid on margin account | [optional] 
**PaymentInLieuPaid** | **decimal** | Payment in lieu of dividends paid | [optional] 
**AdvisorFeesPaid** | **decimal** | Advisor fees paid | [optional] 
**OtherFeesPaid** | **decimal** | Other fees paid | [optional] 
**CorporateBondInterestPaid** | **decimal** | Accrued Interest Paid offset to form 1099-INT box 1, Corporate bond interest income | [optional] 
**UsBondInterestPaid** | **decimal** | Accrued Interest Paid offset to form 1099-INT box 3, accrued U.S. Treasury Notes and Bonds interest income | [optional] 
**TaxExemptInterestPaid** | **decimal** | Accrued Interest Paid offset to form 1099-INT box 8, tax exempt interest income from municipal bonds | [optional] 
**SpecifiedPabInterestPaid** | **decimal** | Accrued Interest Paid offset to form 1099-INT box 9, tax exempt interest income from Private Activity Bonds | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

