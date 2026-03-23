

# DigitalAssetDetail

Tax information for a single digital asset transaction. If reported on Form 1099-B, use Tax1099B and SecurityDetail instead

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**adjustmentCodes** | [**List&lt;CodeAmount&gt;**](CodeAmount.md) | Other adjustments (code and amount) |  [optional] |
|**incomplete** | **Boolean** | This transaction is known to contain incomplete information |  [optional] |
|**exception1** | **Boolean** | This transaction is to be reported on Form 1040 Schedule D, either line 1a for short-term transactions or line 8a for long-term transactions |  [optional] |
|**taxStatementId** | **String** | Value for a unique identifier |  [optional] |
|**multiple** | **Boolean** | This transaction represents multiple transactions reported on a separate statement under Exception 2. Code M is shown on Form 8949 column (f) |  [optional] |
|**cusip** | **String** | CUSIP number or other applicable ID number of the digital asset |  [optional] |
|**checkboxOnForm8949** | **String** | Applicable checkbox on Form 8949. Use code &#x60;G&#x60;, &#x60;H&#x60;, &#x60;J&#x60;, &#x60;K&#x60; or &#x60;Y&#x60;. |  [optional] |
|**digitalAssetCode** | **String** | Box 1a, Code for digital asset. The 9 alphanumeric characters of the Digital Token Identification Foundation (DTIF) code associated with the name of the digital asset shown in box 1b for which the amounts are being reported. If the digital asset is not registered with DTIF, enter &#x60;999999999&#x60; |  [optional] |
|**digitalAssetName** | **String** | Box 1b, Name of digital asset as registered with the Digital Token Identification Foundation (DTIF) for the digital asset code in box 1a |  [optional] |
|**units** | **String** | Box 1c, Number of digital asset units sold, exchanged or disposed of in the transaction up to 18 decimal places |  [optional] |
|**dateAcquired** | **LocalDate** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) |  [optional] |
|**variousDatesAcquired** | **Boolean** | Whether Form 8949 should reflect various acquisition dates |  [optional] |
|**dateOfSale** | **LocalDate** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) |  [optional] |
|**proceeds** | **BigDecimal** | Box 1f, Total proceeds (not price per unit) |  [optional] |
|**costBasis** | **BigDecimal** | Box 1g, Cost or other basis |  [optional] |
|**accruedMarketDiscount** | **BigDecimal** | Box 1h, Amount of accrued market discount |  [optional] |
|**washSaleLossDisallowed** | **BigDecimal** | Box 1i, Wash sale loss disallowed |  [optional] |
|**basisReported** | **Boolean** | Box 2, Whether basis was reported to IRS |  [optional] |
|**grossOrNet** | **SaleProceedsType** |  |  [optional] |
|**qof** | **Boolean** | Box 3b, Proceeds from Qualified Opportunity Fund (QOF) |  [optional] |
|**federalTaxWithheld** | **BigDecimal** | Box 4, Federal income tax withheld |  [optional] |
|**lossNotAllowed** | **Boolean** | Box 5, True if loss is not allowed based on proceeds |  [optional] |
|**longOrShort** | **SaleTermType** |  |  [optional] |
|**ordinary** | **Boolean** | Box 6, Whether gain or loss was Ordinary |  [optional] |
|**cash** | **Boolean** | Box 7, Whether proceeds in 1f are only cash |  [optional] |
|**customerInformation** | **Boolean** | Box 8, Whether broker relied on customer-provided acquisition information |  [optional] |
|**noncoveredSecurity** | **Boolean** | Box 9, Whether digital asset is a noncovered security |  [optional] |
|**stablecoinProceeds** | **Boolean** | Box 11a, Whether aggregate gross proceeds in 1f are qualifying stablecoins |  [optional] |
|**nftProceeds** | **Boolean** | Box 11a, Whether aggregate gross proceeds in 1f are specified Non-Fungible Tokens (NFTs) |  [optional] |
|**numberOfTransactions** | **BigDecimal** | Box 11b, The number of transactions if aggregate gross proceeds in 11a are qualifying stablecoins or specified NFTs |  [optional] |
|**firstSaleProceeds** | **BigDecimal** | Box 11c, For reporting the sale of specified NFTs, amount of the gross proceeds that are attributable to first sales by creator or minter, not entered in Box 1f |  [optional] |
|**unitsTransferredIn** | **String** | Box 12a, The number of units transferred into custodial account, up to 18 decimal places |  [optional] |
|**transferInDate** | **LocalDate** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) |  [optional] |
|**stateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 14-16, State and Local tax withholding |  [optional] |



