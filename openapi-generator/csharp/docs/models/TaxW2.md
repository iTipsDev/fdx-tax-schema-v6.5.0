# Org.OpenAPITools.Model.TaxW2
Wage and Tax Statement, from Employer (boxes b-c as issuer) to Employee (boxes a, e-f as recipient)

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
**ControlNumber** | **string** | Box d, Control number | [optional] 
**Wages** | **decimal** | Box 1, Wages, tips, other compensation | [optional] 
**FederalTaxWithheld** | **decimal** | Box 2, Federal income tax withheld | [optional] 
**SocialSecurityWages** | **decimal** | Box 3, Social security wages | [optional] 
**SocialSecurityTaxWithheld** | **decimal** | Box 4, Social security tax withheld | [optional] 
**MedicareWages** | **decimal** | Box 5, Medicare wages and tips | [optional] 
**MedicareTaxWithheld** | **decimal** | Box 6, Medicare tax withheld | [optional] 
**SocialSecurityTips** | **decimal** | Box 7, Social security tips | [optional] 
**AllocatedTips** | **decimal** | Box 8, Allocated tips | [optional] 
**DependentCareBenefit** | **decimal** | Box 10, Dependent care benefits | [optional] 
**NonQualifiedPlan** | **decimal** | Box 11, Nonqualified plans | [optional] 
**Codes** | [**List&lt;CodeAmount&gt;**](CodeAmount.md) | Box 12, Codes and amounts | [optional] 
**Statutory** | **bool** | Box 13, Statutory employee | [optional] 
**RetirementPlan** | **bool** | Box 13, Retirement plan | [optional] 
**ThirdPartySickPay** | **bool** | Box 13, Third-party sick pay | [optional] 
**EsppQualified** | **decimal** | Employee Stock Purchase Plan Qualified Disposition amount | [optional] 
**EsppNonQualified** | **decimal** | Employee Stock Purchase Plan Nonqualified Disposition amount | [optional] 
**Other** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 14, Other descriptions and amounts | [optional] 
**StateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 15-20, State and Local tax withholding | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

