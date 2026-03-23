# Org.OpenAPITools.Model.Tax1099Patr
Taxable Distributions Received From Cooperatives, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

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
**AccountNumber** | **string** | Account number | [optional] 
**PatronageDividends** | **decimal** | Box 1, Patronage dividends | [optional] 
**NonpatronageDistributions** | **decimal** | Box 2, Nonpatronage distributions | [optional] 
**PerUnitRetainAllocations** | **decimal** | Box 3, Per-unit retain allocations | [optional] 
**FederalTaxWithheld** | **decimal** | Box 4, Federal income tax withheld | [optional] 
**Redemption** | **decimal** | Box 5, Redemption of nonqualified notices and retain allocations | [optional] 
**Section199Deduction** | **decimal** | Box 6, Section 199A(g) deduction | [optional] 
**QualifiedPayments** | **decimal** | Box 7, Qualified payments | [optional] 
**Section199QualifiedItems** | **decimal** | Box 8, Section 199A(a) qualified items | [optional] 
**Section199SstbItems** | **decimal** | Box 9, Section 199A(a) SSTB (Specified Service Trade or Business) items | [optional] 
**InvestmentCredit** | **decimal** | Box 10, Investment credit | [optional] 
**WorkOpportunityCredit** | **decimal** | Box 11, Work opportunity credit | [optional] 
**OtherCreditsAndDeductions** | **decimal** | Box 12, Other credits and deductions | [optional] 
**SpecifiedCoop** | **bool** | Box 13, Specified Cooperative | [optional] 
**StateAndLocal** | [**StateAndLocalTaxWithholding**](StateAndLocalTaxWithholding.md) |  | [optional] 
**SecondTinNotice** | **bool** | Second TIN Notice | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

