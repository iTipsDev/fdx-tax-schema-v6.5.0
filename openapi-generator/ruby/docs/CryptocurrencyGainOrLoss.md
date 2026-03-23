# OpenapiClient::CryptocurrencyGainOrLoss

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **cryptocurrency_name** | **String** | Cryptocurrency name (e.g. Bitcoin) | [optional] |
| **symbol** | **String** | Cryptocurrency abbreviation or symbol (e.g. BTC) | [optional] |
| **quantity** | **Float** | Quantity (e.g. 0.0125662) | [optional] |
| **sale_description** | **String** | Description of property (1099-B box 1a) | [optional] |
| **date_acquired** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |
| **various_dates_acquired** | **Boolean** | Acquired on various dates (1099-B box 1b) | [optional] |
| **date_of_sale** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |
| **sales_price** | **Float** | Proceeds (not price per share, 1099-B box 1d) | [optional] |
| **cost_basis** | **Float** | Cost or other basis (1099-B box 1e) | [optional] |
| **long_or_short** | [**SaleTermType**](SaleTermType.md) |  | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::CryptocurrencyGainOrLoss.new(
  cryptocurrency_name: null,
  symbol: null,
  quantity: null,
  sale_description: null,
  date_acquired: Wed Jul 14 18:00:00 MDT 2021,
  various_dates_acquired: null,
  date_of_sale: Wed Jul 14 18:00:00 MDT 2021,
  sales_price: null,
  cost_basis: null,
  long_or_short: null
)
```

