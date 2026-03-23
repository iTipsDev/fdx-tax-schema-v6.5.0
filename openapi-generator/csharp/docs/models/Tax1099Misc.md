# Org.OpenAPITools.Model.Tax1099Misc
Miscellaneous Income, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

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
**Rents** | **decimal** | Box 1, Rents | [optional] 
**Royalties** | **decimal** | Box 2, Royalties | [optional] 
**OtherIncome** | **decimal** | Box 3, Other income | [optional] 
**FederalTaxWithheld** | **decimal** | Box 4, Federal income tax withheld | [optional] 
**FishingBoatProceeds** | **decimal** | Box 5, Fishing boat proceeds | [optional] 
**MedicalHealthPayment** | **decimal** | Box 6, Medical and health care payments | [optional] 
**PayerDirectSales** | **bool** | Box 7, Payer made direct sales of $5,000 or more of consumer products to a buyer (recipient) for resale | [optional] 
**SubstitutePayments** | **decimal** | Box 8, Substitute payments in lieu of dividends or interest | [optional] 
**CropInsurance** | **decimal** | Box 9, Crop insurance proceeds | [optional] 
**SecondTinNotice** | **bool** | Second TIN Notice | [optional] 
**GrossAttorney** | **decimal** | Box 10, Gross proceeds paid to an attorney | [optional] 
**FishPurchased** | **decimal** | Box 11, Fish purchased for resale | [optional] 
**Section409ADeferrals** | **decimal** | Box 12, Section 409A deferrals | [optional] 
**ForeignAccountTaxCompliance** | **bool** | Box 13, FATCA filing requirement | [optional] 
**ExcessGolden** | **decimal** | Box 14, Excess golden parachute payments. Moved to 1099-NEC Box 3 for tax year 2025 | [optional] 
**NonQualifiedDeferredCompensation** | **decimal** | Box 15, Nonqualified Deferred Compensation | [optional] 
**StateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 16-18, State and Local tax withholding | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

