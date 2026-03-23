# Org.OpenAPITools.Model.SecurityDetail
Tax information for a single security transaction. If reported on Form 1099-DA, use Tax1099Da and DigitalAssetDetail instead

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Multiple** | **bool** | This transaction represents multiple transactions reported on a separate statement under Exception 2. Code M is shown on Form 8949 column (f) | [optional] 
**Incomplete** | **bool** | This transaction is known to contain incomplete information | [optional] 
**Exception1** | **bool** | This transaction is to be reported on Form 1040 Schedule D, either line 1a for short-term transactions or line 8a for long-term transactions | [optional] 
**TaxStatementId** | **string** | Value for a unique identifier | [optional] 
**Cusip** | **string** | CUSIP number | [optional] 
**CheckboxOnForm8949** | **string** | Applicable checkbox on Form 8949. Use code &#x60;A&#x60;, &#x60;B&#x60;, &#x60;D&#x60;, &#x60;E&#x60;, or &#x60;X&#x60; | [optional] 
**SecurityName** | **string** | Security name | [optional] 
**NumberOfShares** | **decimal** | Number of shares | [optional] 
**SaleDescription** | **string** | Box 1a, Description of property | [optional] 
**DateAcquired** | **DateOnly** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**VariousDatesAcquired** | **bool** | Box 1b, whether Form 8949 should reflect various acquisition dates | [optional] 
**DateOfSale** | **DateOnly** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**SalesPrice** | **decimal** | Box 1d, Proceeds (not price per share) | [optional] 
**AccruedMarketDiscount** | **decimal** | Box 1f, Accrued market discount | [optional] 
**AdjustmentCodes** | [**List&lt;CodeAmount&gt;**](CodeAmount.md) | Other adjustments (code and amount) | [optional] 
**CostBasis** | **decimal** | Box 1e, Cost or other basis | [optional] 
**CorrectedCostBasis** | **decimal** | Corrected cost basis. May be supplied in lieu of adjustmentCode code B. If both adjustmentCodes and correctedCostBasis are supplied, costBasis plus adjustmentCode B should equal correctedCostBasis | [optional] 
**WashSaleLossDisallowed** | **decimal** | Box 1g, Wash sale loss disallowed | [optional] 
**LongOrShort** | **SaleTermType** |  | [optional] 
**Ordinary** | **bool** | Box 2, Ordinary | [optional] 
**Collectible** | **bool** | Box 3, Collectibles | [optional] 
**Qof** | **bool** | Box 3, Qualified Opportunity Fund (QOF) | [optional] 
**FederalTaxWithheld** | **decimal** | Box 4, Federal income tax withheld | [optional] 
**NoncoveredSecurity** | **bool** | Box 5, Noncovered security | [optional] 
**GrossOrNet** | **SaleProceedsType** |  | [optional] 
**LossNotAllowed** | **bool** | Box 7, Loss not allowed based on proceeds | [optional] 
**BasisReported** | **bool** | Box 12, Basis reported to IRS | [optional] 
**StateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 14-16, State and Local tax withholding | [optional] 
**ForeignAccountTaxCompliance** | **bool** | Foreign account tax compliance | [optional] 
**ExpiredOption** | **ExpiredOptionType** |  | [optional] 
**InvestmentSaleType** | **InvestmentSaleType** |  | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

