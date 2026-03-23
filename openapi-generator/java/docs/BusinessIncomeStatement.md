

# BusinessIncomeStatement

Business Income Statement for IRS Form 1040 Schedule C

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
|**businessName** | **String** | Box C, Business name |  [optional] |
|**sales** | **BigDecimal** | Box 1, Gross receipts or sales |  [optional] |
|**returns** | **BigDecimal** | Box 2, Returns and allowances |  [optional] |
|**otherIncome** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 6, Other income, including federal and state gasoline or fuel tax credit or refund |  [optional] |
|**advertising** | **BigDecimal** | Box 8, Advertising |  [optional] |
|**carAndTruck** | **BigDecimal** | Box 9, Car and truck expenses |  [optional] |
|**commissions** | **BigDecimal** | Box 10, Commissions and fees |  [optional] |
|**contractLabor** | **BigDecimal** | Box 11, Contract labor |  [optional] |
|**depletion** | **BigDecimal** | Box 12, Depletion |  [optional] |
|**depreciation** | **BigDecimal** | Box 13, Depreciation |  [optional] |
|**employeeBenefits** | **BigDecimal** | Box 14, Employee benefit programs |  [optional] |
|**insurance** | **BigDecimal** | Box 15, Insurance |  [optional] |
|**mortgageInterest** | **BigDecimal** | Box 16a, Mortgage interest |  [optional] |
|**otherInterest** | **BigDecimal** | Box 16b, Other interest |  [optional] |
|**legal** | **BigDecimal** | Box 17, Legal and professional services |  [optional] |
|**office** | **BigDecimal** | Box 18, Office expense |  [optional] |
|**pension** | **BigDecimal** | Box 19, Pension and profit-sharing plans |  [optional] |
|**equipmentRent** | **BigDecimal** | Box 20a, Equipment rent |  [optional] |
|**otherRent** | **BigDecimal** | Box 20b, Other rent |  [optional] |
|**repairs** | **BigDecimal** | Box 21, Repairs and maintenance |  [optional] |
|**supplies** | **BigDecimal** | Box 22, Supplies |  [optional] |
|**taxes** | **BigDecimal** | Box 23, Taxes and licenses |  [optional] |
|**travel** | **BigDecimal** | Box 24a, Travel |  [optional] |
|**meals** | **BigDecimal** | Box 24b, Deductible meals |  [optional] |
|**utilities** | **BigDecimal** | Box 25, Utilities |  [optional] |
|**wages** | **BigDecimal** | Box 26, Wages |  [optional] |
|**otherExpenses** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 27, Other expenses |  [optional] |
|**beginningInventory** | **BigDecimal** | Box 35, Inventory at beginning of year |  [optional] |
|**purchases** | **BigDecimal** | Box 36, Purchases |  [optional] |
|**costOfLabor** | **BigDecimal** | Box 37, Cost of labor |  [optional] |
|**materials** | **BigDecimal** | Box 38, Materials and supplies |  [optional] |
|**otherCosts** | [**List&lt;DescriptionAmount&gt;**](DescriptionAmount.md) | Box 39, Other costs |  [optional] |
|**endingInventory** | **BigDecimal** | Box 41, Inventory at end of year |  [optional] |
|**capitalExpenditures** | [**List&lt;DateAmount&gt;**](DateAmount.md) | Capital expenditures, for use in calculating Depreciation |  [optional] |



