

# FarmIncomeStatement

Farm Income Statement for IRS Form 1040 Schedule F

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
|**cropOrActivity** | **String** | Box A, Principal crop or activity |  [optional] |
|**sales** | **BigDecimal** | Box 1a, Sales of livestock and other resale items |  [optional] |
|**costOfItemsSold** | **BigDecimal** | Box 1b, Cost or other basis of livestock or other items |  [optional] |
|**salesOfRaised** | **BigDecimal** | Box 2, Sales of livestock, produce, grains, and other products you raised |  [optional] |
|**coopDistributions** | **BigDecimal** | Box 3a, Cooperative distributions |  [optional] |
|**agProgramPayments** | **BigDecimal** | Box 4a, Agricultural program payments |  [optional] |
|**cccLoans** | **BigDecimal** | Box 5a, Commodity Credit Corporation (CCC) loans reported under election |  [optional] |
|**cropInsuranceProceeds** | **BigDecimal** | Box 6a, Crop insurance proceeds and federal crop disaster payments |  [optional] |
|**customHireIncome** | **BigDecimal** | Box 7, Custom hire (machine work) income |  [optional] |
|**otherIncome** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 8, Other income |  [optional] |
|**carAndTruck** | **BigDecimal** | Box 10, Car and truck expenses |  [optional] |
|**chemicals** | **BigDecimal** | Box 11, Chemicals |  [optional] |
|**conservation** | **BigDecimal** | Box 12, Conservation expenses |  [optional] |
|**customHireExpenses** | **BigDecimal** | Box 13, Custom hire (machine work)  |  [optional] |
|**depreciation** | **BigDecimal** | Box 14, Depreciation |  [optional] |
|**employeeBenefitPrograms** | **BigDecimal** | Box 15, Employee benefit programs |  [optional] |
|**feed** | **BigDecimal** | Box 16, Feed |  [optional] |
|**fertilizers** | **BigDecimal** | Box 17, Fertilizers and lime |  [optional] |
|**freight** | **BigDecimal** | Box 18, Freight and trucking |  [optional] |
|**fuel** | **BigDecimal** | Box 19, Gasoline, fuel, and oil |  [optional] |
|**insurance** | **BigDecimal** | Box 20, Insurance (other than health) |  [optional] |
|**mortgageInterest** | **BigDecimal** | Box 21a, Mortgage Interest |  [optional] |
|**otherInterest** | **BigDecimal** | Box 21b, Other interest |  [optional] |
|**laborHired** | **BigDecimal** | Box 22, Labor hired |  [optional] |
|**pension** | **BigDecimal** | Box 23, Pension and profit-sharing plans |  [optional] |
|**equipmentRent** | **BigDecimal** | Box 24a, Rent or lease: Vehicles, machinery, equipment |  [optional] |
|**otherRent** | **BigDecimal** | Box 24b, Rent or lease: Other |  [optional] |
|**repairs** | **BigDecimal** | Box 25, Repairs and maintenance |  [optional] |
|**seeds** | **BigDecimal** | Box 26, Seeds and plants |  [optional] |
|**storage** | **BigDecimal** | Box 27, Storage and warehousing |  [optional] |
|**supplies** | **BigDecimal** | Box 28, Supplies |  [optional] |
|**taxes** | **BigDecimal** | Box 29, Taxes |  [optional] |
|**utilities** | **BigDecimal** | Box 30, Utilities |  [optional] |
|**veterinary** | **BigDecimal** | Box 31, Veterinary, breeding, and medicine |  [optional] |
|**otherExpenses** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 32, Other expenses |  [optional] |
|**capitalExpenditures** | [**List&lt;DateAmount&gt;**](DateAmount.md) | Capital expenditures, for use in calculating Depreciation |  [optional] |



