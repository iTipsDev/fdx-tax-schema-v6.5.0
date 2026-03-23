# Org.OpenAPITools.Model.FarmRentalIncomeStatement
Farm Rental Income Statement for IRS Form 4835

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
**IncomeFromProduction** | **decimal** | Box 1, Income from production of livestock, produce, grains, and other crops | [optional] 
**CoopDistributions** | **decimal** | Box 2a, Cooperative distributions | [optional] 
**AgProgramPayments** | **decimal** | Box 3a, Agricultural program payments | [optional] 
**CccLoans** | **decimal** | Box 4a, Commodity Credit Corporation (CCC) loans reported under election | [optional] 
**CropInsuranceProceeds** | **decimal** | Box 5a, Crop insurance proceeds and federal crop disaster payments | [optional] 
**OtherIncome** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 6, Other income | [optional] 
**CarAndTruck** | **decimal** | Box 8, Car and truck expenses | [optional] 
**Chemicals** | **decimal** | Box 9, Chemicals | [optional] 
**Conservation** | **decimal** | Box 10, Conservation expenses | [optional] 
**CustomHireExpenses** | **decimal** | Box 11, Custom hire (machine work)  | [optional] 
**Depreciation** | **decimal** | Box 12, Depreciation | [optional] 
**EmployeeBenefitPrograms** | **decimal** | Box 13, Employee benefit programs | [optional] 
**Feed** | **decimal** | Box 14, Feed | [optional] 
**Fertilizers** | **decimal** | Box 15, Fertilizers and lime | [optional] 
**Freight** | **decimal** | Box 16, Freight and trucking | [optional] 
**Fuel** | **decimal** | Box 17, Gasoline, fuel, and oil | [optional] 
**Insurance** | **decimal** | Box 18, Insurance (other than health) | [optional] 
**MortgageInterest** | **decimal** | Box 19a, Mortgage Interest | [optional] 
**OtherInterest** | **decimal** | Box 19b, Other interest | [optional] 
**LaborHired** | **decimal** | Box 20, Labor hired | [optional] 
**Pension** | **decimal** | Box 21, Pension and profit-sharing plans | [optional] 
**EquipmentRent** | **decimal** | Box 22a, Rent or lease: Vehicles, machinery, equipment | [optional] 
**OtherRent** | **decimal** | Box 22b, Rent or lease: Other | [optional] 
**Repairs** | **decimal** | Box 23, Repairs and maintenance | [optional] 
**Seeds** | **decimal** | Box 24, Seeds and plants | [optional] 
**Storage** | **decimal** | Box 25, Storage and warehousing | [optional] 
**Supplies** | **decimal** | Box 26, Supplies | [optional] 
**Taxes** | **decimal** | Box 27, Taxes | [optional] 
**Utilities** | **decimal** | Box 28, Utilities | [optional] 
**Veterinary** | **decimal** | Box 29, Veterinary, breeding, and medicine | [optional] 
**OtherExpenses** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 30, Other expenses | [optional] 
**CapitalExpenditures** | [**List&lt;DateAmount&gt;**](DateAmount.md) | Capital expenditures, for use in calculating Depreciation | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

