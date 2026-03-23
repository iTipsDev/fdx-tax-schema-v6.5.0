# Org.OpenAPITools.Model.Tax1099Div
Dividends and Distributions, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-6th boxes)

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
**OrdinaryDividends** | **decimal** | Box 1a, Total ordinary dividends | [optional] 
**QualifiedDividends** | **decimal** | Box 1b, Qualified dividends | [optional] 
**TotalCapitalGain** | **decimal** | Box 2a, Total capital gain distributions | [optional] 
**Unrecaptured1250Gain** | **decimal** | Box 2b, Unrecaptured Section 1250 gain | [optional] 
**Section1202Gain** | **decimal** | Box 2c, Section 1202 gain | [optional] 
**CollectiblesGain** | **decimal** | Box 2d, Collectibles (28%) gain | [optional] 
**Section897Dividends** | **decimal** | Box 2e, Section 897 ordinary dividends | [optional] 
**Section897CapitalGain** | **decimal** | Box 2f, Section 897 capital gain | [optional] 
**NonTaxableDistribution** | **decimal** | Box 3, Nondividend distributions | [optional] 
**FederalTaxWithheld** | **decimal** | Box 4, Federal income tax withheld | [optional] 
**Section199ADividends** | **decimal** | Box 5, Section 199A dividends | [optional] 
**InvestmentExpenses** | **decimal** | Box 6, Investment expenses | [optional] 
**ForeignTaxPaid** | **decimal** | Box 7, Foreign tax paid | [optional] 
**ForeignCountry** | **string** | Box 8, Foreign country or U.S. possession | [optional] 
**CashLiquidation** | **decimal** | Box 9, Cash liquidation distributions | [optional] 
**NonCashLiquidation** | **decimal** | Box 10, Noncash liquidation distributions | [optional] 
**ForeignAccountTaxCompliance** | **bool** | Box 11, FATCA filing requirement | [optional] 
**TaxExemptInterestDividend** | **decimal** | Box 12, Exempt-interest dividends | [optional] 
**SpecifiedPabInterestDividend** | **decimal** | Box 13, Specified private activity bond interest dividends | [optional] 
**StateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 14-16, State and Local tax withholding | [optional] 
**ForeignIncomes** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Foreign income information | [optional] 
**StateTaxExemptIncomes** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Tax exempt income state information | [optional] 
**SecondTinNotice** | **bool** | Second TIN Notice | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

