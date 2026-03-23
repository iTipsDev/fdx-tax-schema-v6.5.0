# Org.OpenAPITools.Model.Tax1099Oid
Original Issue Discount, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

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
**ForeignAccountTaxCompliance** | **bool** | FATCA filing requirement | [optional] 
**AccountNumber** | **string** | Account number | [optional] 
**OriginalIssueDiscount** | **decimal** | Box 1, Original issue discount | [optional] 
**OtherPeriodicInterest** | **decimal** | Box 2, Other periodic interest | [optional] 
**EarlyWithdrawalPenalty** | **decimal** | Box 3, Early withdrawal penalty | [optional] 
**FederalTaxWithheld** | **decimal** | Box 4, Federal income tax withheld | [optional] 
**MarketDiscount** | **decimal** | Box 5, Market discount | [optional] 
**AcquisitionPremium** | **decimal** | Box 6, Acquisition premium | [optional] 
**OidDescription** | **string** | Box 7, Description | [optional] 
**DiscountOnTreasuryObligations** | **decimal** | Box 8, Original issue discount on U.S. Treasury obligations | [optional] 
**InvestmentExpenses** | **decimal** | Box 9, Investment expenses | [optional] 
**BondPremium** | **decimal** | Box 10, Bond premium | [optional] 
**TaxExemptOid** | **decimal** | Box 11, Tax-exempt OID | [optional] 
**StateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 12-14, State and Local tax withheld | [optional] 
**StateExemptOid** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Supplemental: State name and tax-exempt OID by state | [optional] 
**SecondTinNotice** | **bool** | Second TIN Notice | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

