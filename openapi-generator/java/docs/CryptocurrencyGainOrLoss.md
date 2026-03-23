

# CryptocurrencyGainOrLoss

Tax information for a single cryptocurrency transaction. Replaced summer of 2025 by Tax1099Da for IRS form 1099-DA

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**cryptocurrencyName** | **String** | Cryptocurrency name (e.g. Bitcoin) |  [optional] |
|**symbol** | **String** | Cryptocurrency abbreviation or symbol (e.g. BTC) |  [optional] |
|**quantity** | **BigDecimal** | Quantity (e.g. 0.0125662) |  [optional] |
|**saleDescription** | **String** | Description of property (1099-B box 1a) |  [optional] |
|**dateAcquired** | **LocalDate** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) |  [optional] |
|**variousDatesAcquired** | **Boolean** | Acquired on various dates (1099-B box 1b) |  [optional] |
|**dateOfSale** | **LocalDate** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) |  [optional] |
|**salesPrice** | **BigDecimal** | Proceeds (not price per share, 1099-B box 1d) |  [optional] |
|**costBasis** | **BigDecimal** | Cost or other basis (1099-B box 1e) |  [optional] |
|**longOrShort** | **SaleTermType** |  |  [optional] |



