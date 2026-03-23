

# SecurityDetail

Tax information for a single security transaction. If reported on Form 1099-DA, use Tax1099Da and DigitalAssetDetail instead

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**multiple** | **Boolean** | This transaction represents multiple transactions reported on a separate statement under Exception 2. Code M is shown on Form 8949 column (f) |  [optional] |
|**incomplete** | **Boolean** | This transaction is known to contain incomplete information |  [optional] |
|**exception1** | **Boolean** | This transaction is to be reported on Form 1040 Schedule D, either line 1a for short-term transactions or line 8a for long-term transactions |  [optional] |
|**taxStatementId** | **String** | Value for a unique identifier |  [optional] |
|**cusip** | **String** | CUSIP number |  [optional] |
|**checkboxOnForm8949** | **String** | Applicable checkbox on Form 8949. Use code &#x60;A&#x60;, &#x60;B&#x60;, &#x60;D&#x60;, &#x60;E&#x60;, or &#x60;X&#x60; |  [optional] |
|**securityName** | **String** | Security name |  [optional] |
|**numberOfShares** | **BigDecimal** | Number of shares |  [optional] |
|**saleDescription** | **String** | Box 1a, Description of property |  [optional] |
|**dateAcquired** | **LocalDate** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) |  [optional] |
|**variousDatesAcquired** | **Boolean** | Box 1b, whether Form 8949 should reflect various acquisition dates |  [optional] |
|**dateOfSale** | **LocalDate** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) |  [optional] |
|**salesPrice** | **BigDecimal** | Box 1d, Proceeds (not price per share) |  [optional] |
|**accruedMarketDiscount** | **BigDecimal** | Box 1f, Accrued market discount |  [optional] |
|**adjustmentCodes** | [**List&lt;CodeAmount&gt;**](CodeAmount.md) | Other adjustments (code and amount) |  [optional] |
|**costBasis** | **BigDecimal** | Box 1e, Cost or other basis |  [optional] |
|**correctedCostBasis** | **BigDecimal** | Corrected cost basis. May be supplied in lieu of adjustmentCode code B. If both adjustmentCodes and correctedCostBasis are supplied, costBasis plus adjustmentCode B should equal correctedCostBasis |  [optional] |
|**washSaleLossDisallowed** | **BigDecimal** | Box 1g, Wash sale loss disallowed |  [optional] |
|**longOrShort** | **SaleTermType** |  |  [optional] |
|**ordinary** | **Boolean** | Box 2, Ordinary |  [optional] |
|**collectible** | **Boolean** | Box 3, Collectibles |  [optional] |
|**qof** | **Boolean** | Box 3, Qualified Opportunity Fund (QOF) |  [optional] |
|**federalTaxWithheld** | **BigDecimal** | Box 4, Federal income tax withheld |  [optional] |
|**noncoveredSecurity** | **Boolean** | Box 5, Noncovered security |  [optional] |
|**grossOrNet** | **SaleProceedsType** |  |  [optional] |
|**lossNotAllowed** | **Boolean** | Box 7, Loss not allowed based on proceeds |  [optional] |
|**basisReported** | **Boolean** | Box 12, Basis reported to IRS |  [optional] |
|**stateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 14-16, State and Local tax withholding |  [optional] |
|**foreignAccountTaxCompliance** | **Boolean** | Foreign account tax compliance |  [optional] |
|**expiredOption** | **ExpiredOptionType** |  |  [optional] |
|**investmentSaleType** | **InvestmentSaleType** |  |  [optional] |



