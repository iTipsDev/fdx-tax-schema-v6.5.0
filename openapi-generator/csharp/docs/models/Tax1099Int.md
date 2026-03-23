# Org.OpenAPITools.Model.Tax1099Int
Interest Income, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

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
**PayerRtn** | **string** | Payer&#39;s RTN | [optional] 
**InterestIncome** | **decimal** | Box 1, Interest income | [optional] 
**EarlyWithdrawalPenalty** | **decimal** | Box 2, Early withdrawal penalty | [optional] 
**UsBondInterest** | **decimal** | Box 3, Interest on U.S. Savings Bonds and Treasury obligations | [optional] 
**FederalTaxWithheld** | **decimal** | Box 4, Federal income tax withheld | [optional] 
**InvestmentExpenses** | **decimal** | Box 5, Investment expenses | [optional] 
**ForeignTaxPaid** | **decimal** | Box 6, Foreign tax paid | [optional] 
**ForeignCountry** | **string** | Box 7, Foreign country or U.S. possession | [optional] 
**TaxExemptInterest** | **decimal** | Box 8, Tax-exempt interest | [optional] 
**SpecifiedPabInterest** | **decimal** | Box 9, Specified private activity bond interest | [optional] 
**MarketDiscount** | **decimal** | Box 10, Market discount | [optional] 
**BondPremium** | **decimal** | Box 11, Bond premium | [optional] 
**UsBondPremium** | **decimal** | Box 12, Bond premium on Treasury obligations | [optional] 
**TaxExemptBondPremium** | **decimal** | Box 13, Bond premium on tax-exempt bond | [optional] 
**CusipNumber** | **string** | Box 14, Tax-exempt bond CUSIP no. | [optional] 
**StateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 15-17, State and Local tax withholding | [optional] 
**ForeignIncomes** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Supplemental foreign income amount information (description is country) | [optional] 
**StateTaxExemptIncome** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Supplemental tax-exempt income by state (description is state) | [optional] 
**SecondTinNotice** | **bool** | Second TIN Notice | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

