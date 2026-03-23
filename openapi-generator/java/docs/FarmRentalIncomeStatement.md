

# FarmRentalIncomeStatement

Farm Rental Income Statement for IRS Form 4835

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**taxYear** | **Integer** | The four-digit year for which a tax form applies. FDX Tax data API was completed with v3.0 in fall of 2018 |  [optional] |
|**corrected** | **Boolean** | True to indicate this is a corrected tax form |  [optional] |
|**accountId** | **String** | Value for a unique identifier |  [optional] |
|**taxFormId** | **String** | Value for a unique identifier |  [optional] |
|**taxFormDate** | **LocalDate** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) |  [optional] |
|**additionalInformation** | **String** | Additional explanation text or content about this tax form |  [optional] |
|**taxFormType** | **TaxFormType** |  |  [optional] |
|**issuer** | [**TaxParty**](TaxParty.md) |  |  [optional] |
|**recipient** | [**TaxParty**](TaxParty.md) |  |  [optional] |
|**attributes** | [**List&lt;TaxFormAttribute&gt;**](TaxFormAttribute.md) | Additional attributes for this tax form when defined fields are not available. Some specific additional attributes already defined by providers: Fields required by [IRS FIRE](https://www.irs.gov/e-file-providers/filing-information-returns-electronically-fire): Name Control, Type of Identification Number (EIN, SSN, ITIN, ATIN). (ATIN is tax ID number for pending adoptions.) Tax form provider field for taxpayer notification: Recipient Email Address. |  [optional] |
|**error** | [**Error**](Error.md) |  |  [optional] |
|**links** | **HateoasLinks** |  |  [optional] |
|**incomeFromProduction** | **BigDecimal** | Box 1, Income from production of livestock, produce, grains, and other crops |  [optional] |
|**coopDistributions** | **BigDecimal** | Box 2a, Cooperative distributions |  [optional] |
|**agProgramPayments** | **BigDecimal** | Box 3a, Agricultural program payments |  [optional] |
|**cccLoans** | **BigDecimal** | Box 4a, Commodity Credit Corporation (CCC) loans reported under election |  [optional] |
|**cropInsuranceProceeds** | **BigDecimal** | Box 5a, Crop insurance proceeds and federal crop disaster payments |  [optional] |
|**otherIncome** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 6, Other income |  [optional] |
|**carAndTruck** | **BigDecimal** | Box 8, Car and truck expenses |  [optional] |
|**chemicals** | **BigDecimal** | Box 9, Chemicals |  [optional] |
|**conservation** | **BigDecimal** | Box 10, Conservation expenses |  [optional] |
|**customHireExpenses** | **BigDecimal** | Box 11, Custom hire (machine work)  |  [optional] |
|**depreciation** | **BigDecimal** | Box 12, Depreciation |  [optional] |
|**employeeBenefitPrograms** | **BigDecimal** | Box 13, Employee benefit programs |  [optional] |
|**feed** | **BigDecimal** | Box 14, Feed |  [optional] |
|**fertilizers** | **BigDecimal** | Box 15, Fertilizers and lime |  [optional] |
|**freight** | **BigDecimal** | Box 16, Freight and trucking |  [optional] |
|**fuel** | **BigDecimal** | Box 17, Gasoline, fuel, and oil |  [optional] |
|**insurance** | **BigDecimal** | Box 18, Insurance (other than health) |  [optional] |
|**mortgageInterest** | **BigDecimal** | Box 19a, Mortgage Interest |  [optional] |
|**otherInterest** | **BigDecimal** | Box 19b, Other interest |  [optional] |
|**laborHired** | **BigDecimal** | Box 20, Labor hired |  [optional] |
|**pension** | **BigDecimal** | Box 21, Pension and profit-sharing plans |  [optional] |
|**equipmentRent** | **BigDecimal** | Box 22a, Rent or lease: Vehicles, machinery, equipment |  [optional] |
|**otherRent** | **BigDecimal** | Box 22b, Rent or lease: Other |  [optional] |
|**repairs** | **BigDecimal** | Box 23, Repairs and maintenance |  [optional] |
|**seeds** | **BigDecimal** | Box 24, Seeds and plants |  [optional] |
|**storage** | **BigDecimal** | Box 25, Storage and warehousing |  [optional] |
|**supplies** | **BigDecimal** | Box 26, Supplies |  [optional] |
|**taxes** | **BigDecimal** | Box 27, Taxes |  [optional] |
|**utilities** | **BigDecimal** | Box 28, Utilities |  [optional] |
|**veterinary** | **BigDecimal** | Box 29, Veterinary, breeding, and medicine |  [optional] |
|**otherExpenses** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 30, Other expenses |  [optional] |
|**capitalExpenditures** | [**List&lt;DateAmount&gt;**](DateAmount.md) | Capital expenditures, for use in calculating Depreciation |  [optional] |



