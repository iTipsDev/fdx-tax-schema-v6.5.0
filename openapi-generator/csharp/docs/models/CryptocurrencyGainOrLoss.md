# Org.OpenAPITools.Model.CryptocurrencyGainOrLoss
Tax information for a single cryptocurrency transaction. Replaced summer of 2025 by Tax1099Da for IRS form 1099-DA

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**CryptocurrencyName** | **string** | Cryptocurrency name (e.g. Bitcoin) | [optional] 
**Symbol** | **string** | Cryptocurrency abbreviation or symbol (e.g. BTC) | [optional] 
**Quantity** | **decimal** | Quantity (e.g. 0.0125662) | [optional] 
**SaleDescription** | **string** | Description of property (1099-B box 1a) | [optional] 
**DateAcquired** | **DateOnly** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**VariousDatesAcquired** | **bool** | Acquired on various dates (1099-B box 1b) | [optional] 
**DateOfSale** | **DateOnly** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**SalesPrice** | **decimal** | Proceeds (not price per share, 1099-B box 1d) | [optional] 
**CostBasis** | **decimal** | Cost or other basis (1099-B box 1e) | [optional] 
**LongOrShort** | **SaleTermType** |  | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

