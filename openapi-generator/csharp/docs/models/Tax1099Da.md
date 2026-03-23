# Org.OpenAPITools.Model.Tax1099Da
Digital Asset Proceeds From Broker Transactions, from FILER (1st-2nd boxes as issuer) to RECIPIENT (3rd-6th boxes). If reported on Form 1099-B, use Tax1099B and SecurityDetail instead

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
**DigitalAssetDetails** | [**List&lt;DigitalAssetDetail&gt;**](DigitalAssetDetail.md) | Boxes 1-16, Digital Asset details | [optional] 
**SecondTinNotice** | **bool** | Second TIN Notice | [optional] 
**FederalTaxWithheld** | **decimal** | Box 4, Total federal income tax withheld across all transactions | [optional] 
**StateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 14-16, Total state and Local tax withholdings across all transactions | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

