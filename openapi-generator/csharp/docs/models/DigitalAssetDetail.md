# Org.OpenAPITools.Model.DigitalAssetDetail
Tax information for a single digital asset transaction. If reported on Form 1099-B, use Tax1099B and SecurityDetail instead

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**AdjustmentCodes** | [**List&lt;CodeAmount&gt;**](CodeAmount.md) | Other adjustments (code and amount) | [optional] 
**Incomplete** | **bool** | This transaction is known to contain incomplete information | [optional] 
**Exception1** | **bool** | This transaction is to be reported on Form 1040 Schedule D, either line 1a for short-term transactions or line 8a for long-term transactions | [optional] 
**TaxStatementId** | **string** | Value for a unique identifier | [optional] 
**Multiple** | **bool** | This transaction represents multiple transactions reported on a separate statement under Exception 2. Code M is shown on Form 8949 column (f) | [optional] 
**Cusip** | **string** | CUSIP number or other applicable ID number of the digital asset | [optional] 
**CheckboxOnForm8949** | **string** | Applicable checkbox on Form 8949. Use code &#x60;G&#x60;, &#x60;H&#x60;, &#x60;J&#x60;, &#x60;K&#x60; or &#x60;Y&#x60;. | [optional] 
**DigitalAssetCode** | **string** | Box 1a, Code for digital asset. The 9 alphanumeric characters of the Digital Token Identification Foundation (DTIF) code associated with the name of the digital asset shown in box 1b for which the amounts are being reported. If the digital asset is not registered with DTIF, enter &#x60;999999999&#x60; | [optional] [default to "999999999"]
**DigitalAssetName** | **string** | Box 1b, Name of digital asset as registered with the Digital Token Identification Foundation (DTIF) for the digital asset code in box 1a | [optional] 
**Units** | **string** | Box 1c, Number of digital asset units sold, exchanged or disposed of in the transaction up to 18 decimal places | [optional] 
**DateAcquired** | **DateOnly** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**VariousDatesAcquired** | **bool** | Whether Form 8949 should reflect various acquisition dates | [optional] 
**DateOfSale** | **DateOnly** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**Proceeds** | **decimal** | Box 1f, Total proceeds (not price per unit) | [optional] 
**CostBasis** | **decimal** | Box 1g, Cost or other basis | [optional] 
**AccruedMarketDiscount** | **decimal** | Box 1h, Amount of accrued market discount | [optional] 
**WashSaleLossDisallowed** | **decimal** | Box 1i, Wash sale loss disallowed | [optional] 
**BasisReported** | **bool** | Box 2, Whether basis was reported to IRS | [optional] 
**GrossOrNet** | **SaleProceedsType** |  | [optional] 
**Qof** | **bool** | Box 3b, Proceeds from Qualified Opportunity Fund (QOF) | [optional] 
**FederalTaxWithheld** | **decimal** | Box 4, Federal income tax withheld | [optional] 
**LossNotAllowed** | **bool** | Box 5, True if loss is not allowed based on proceeds | [optional] 
**LongOrShort** | **SaleTermType** |  | [optional] 
**Ordinary** | **bool** | Box 6, Whether gain or loss was Ordinary | [optional] 
**Cash** | **bool** | Box 7, Whether proceeds in 1f are only cash | [optional] 
**CustomerInformation** | **bool** | Box 8, Whether broker relied on customer-provided acquisition information | [optional] 
**NoncoveredSecurity** | **bool** | Box 9, Whether digital asset is a noncovered security | [optional] 
**StablecoinProceeds** | **bool** | Box 11a, Whether aggregate gross proceeds in 1f are qualifying stablecoins | [optional] 
**NftProceeds** | **bool** | Box 11a, Whether aggregate gross proceeds in 1f are specified Non-Fungible Tokens (NFTs) | [optional] 
**NumberOfTransactions** | **decimal** | Box 11b, The number of transactions if aggregate gross proceeds in 11a are qualifying stablecoins or specified NFTs | [optional] 
**FirstSaleProceeds** | **decimal** | Box 11c, For reporting the sale of specified NFTs, amount of the gross proceeds that are attributable to first sales by creator or minter, not entered in Box 1f | [optional] 
**UnitsTransferredIn** | **string** | Box 12a, The number of units transferred into custodial account, up to 18 decimal places | [optional] 
**TransferInDate** | **DateOnly** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**StateAndLocal** | [**List&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 14-16, State and Local tax withholding | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

