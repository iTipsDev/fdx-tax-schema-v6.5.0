# Org.OpenAPITools.Model.RoyaltyIncomeStatement
Royalty Income Statement for IRS Form 1040 Schedule E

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
**PropertyAddress** | [**Address**](Address.md) |  | [optional] 
**Royalties** | **decimal** | Box 3, Royalties received | [optional] 
**Advertising** | **decimal** | Box 5, Advertising | [optional] 
**Auto** | **decimal** | Box 6, Auto and travel | [optional] 
**Cleaning** | **decimal** | Box 7, Cleaning and maintenance | [optional] 
**Commissions** | **decimal** | Box 8, Commissions | [optional] 
**Insurance** | **decimal** | Box 9, Insurance | [optional] 
**Legal** | **decimal** | Box 10, Legal and other professional fees | [optional] 
**ManagementFees** | **decimal** | Box 11, Management fees | [optional] 
**MortgageInterest** | **decimal** | Box 12, Mortgage interest paid to banks, etc. | [optional] 
**OtherInterest** | **decimal** | Box 13, Other interest | [optional] 
**Repairs** | **decimal** | Box 14, Repairs | [optional] 
**Supplies** | **decimal** | Box 15, Supplies | [optional] 
**Taxes** | **decimal** | Box 16, Taxes | [optional] 
**Utilities** | **decimal** | Box 17, Utilities | [optional] 
**DepletionExpense** | **decimal** | Box 18, Depletion | [optional] 
**OtherExpenses** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 19, Other expenses | [optional] 
**CapitalExpenditures** | [**List&lt;DateAmount&gt;**](DateAmount.md) | Capital expenditures, for use in calculating Depreciation | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

