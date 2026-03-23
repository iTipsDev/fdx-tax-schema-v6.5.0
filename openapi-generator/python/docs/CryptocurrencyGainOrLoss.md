# CryptocurrencyGainOrLoss

Tax information for a single cryptocurrency transaction. Replaced summer of 2025 by Tax1099Da for IRS form 1099-DA

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**cryptocurrency_name** | **str** | Cryptocurrency name (e.g. Bitcoin) | [optional] 
**symbol** | **str** | Cryptocurrency abbreviation or symbol (e.g. BTC) | [optional] 
**quantity** | **float** | Quantity (e.g. 0.0125662) | [optional] 
**sale_description** | **str** | Description of property (1099-B box 1a) | [optional] 
**date_acquired** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**various_dates_acquired** | **bool** | Acquired on various dates (1099-B box 1b) | [optional] 
**date_of_sale** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**sales_price** | **float** | Proceeds (not price per share, 1099-B box 1d) | [optional] 
**cost_basis** | **float** | Cost or other basis (1099-B box 1e) | [optional] 
**long_or_short** | [**SaleTermType**](SaleTermType.md) |  | [optional] 

## Example

```python
from openapi_client.models.cryptocurrency_gain_or_loss import CryptocurrencyGainOrLoss

# TODO update the JSON string below
json = "{}"
# create an instance of CryptocurrencyGainOrLoss from a JSON string
cryptocurrency_gain_or_loss_instance = CryptocurrencyGainOrLoss.from_json(json)
# print the JSON string representation of the object
print(CryptocurrencyGainOrLoss.to_json())

# convert the object into a dict
cryptocurrency_gain_or_loss_dict = cryptocurrency_gain_or_loss_instance.to_dict()
# create an instance of CryptocurrencyGainOrLoss from a dict
cryptocurrency_gain_or_loss_from_dict = CryptocurrencyGainOrLoss.from_dict(cryptocurrency_gain_or_loss_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


