# DigitalAssetDetail

Tax information for a single digital asset transaction. If reported on Form 1099-B, use Tax1099B and SecurityDetail instead

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**adjustment_codes** | [**List[CodeAmount]**](CodeAmount.md) | Other adjustments (code and amount) | [optional] 
**incomplete** | **bool** | This transaction is known to contain incomplete information | [optional] 
**exception1** | **bool** | This transaction is to be reported on Form 1040 Schedule D, either line 1a for short-term transactions or line 8a for long-term transactions | [optional] 
**tax_statement_id** | **str** | Value for a unique identifier | [optional] 
**multiple** | **bool** | This transaction represents multiple transactions reported on a separate statement under Exception 2. Code M is shown on Form 8949 column (f) | [optional] 
**cusip** | **str** | CUSIP number or other applicable ID number of the digital asset | [optional] 
**checkbox_on_form8949** | **str** | Applicable checkbox on Form 8949. Use code &#x60;G&#x60;, &#x60;H&#x60;, &#x60;J&#x60;, &#x60;K&#x60; or &#x60;Y&#x60;. | [optional] 
**digital_asset_code** | **str** | Box 1a, Code for digital asset. The 9 alphanumeric characters of the Digital Token Identification Foundation (DTIF) code associated with the name of the digital asset shown in box 1b for which the amounts are being reported. If the digital asset is not registered with DTIF, enter &#x60;999999999&#x60; | [optional] [default to '999999999']
**digital_asset_name** | **str** | Box 1b, Name of digital asset as registered with the Digital Token Identification Foundation (DTIF) for the digital asset code in box 1a | [optional] 
**units** | **str** | Box 1c, Number of digital asset units sold, exchanged or disposed of in the transaction up to 18 decimal places | [optional] 
**date_acquired** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**various_dates_acquired** | **bool** | Whether Form 8949 should reflect various acquisition dates | [optional] 
**date_of_sale** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**proceeds** | **float** | Box 1f, Total proceeds (not price per unit) | [optional] 
**cost_basis** | **float** | Box 1g, Cost or other basis | [optional] 
**accrued_market_discount** | **float** | Box 1h, Amount of accrued market discount | [optional] 
**wash_sale_loss_disallowed** | **float** | Box 1i, Wash sale loss disallowed | [optional] 
**basis_reported** | **bool** | Box 2, Whether basis was reported to IRS | [optional] 
**gross_or_net** | [**SaleProceedsType**](SaleProceedsType.md) |  | [optional] 
**qof** | **bool** | Box 3b, Proceeds from Qualified Opportunity Fund (QOF) | [optional] 
**federal_tax_withheld** | **float** | Box 4, Federal income tax withheld | [optional] 
**loss_not_allowed** | **bool** | Box 5, True if loss is not allowed based on proceeds | [optional] 
**long_or_short** | [**SaleTermType**](SaleTermType.md) |  | [optional] 
**ordinary** | **bool** | Box 6, Whether gain or loss was Ordinary | [optional] 
**cash** | **bool** | Box 7, Whether proceeds in 1f are only cash | [optional] 
**customer_information** | **bool** | Box 8, Whether broker relied on customer-provided acquisition information | [optional] 
**noncovered_security** | **bool** | Box 9, Whether digital asset is a noncovered security | [optional] 
**stablecoin_proceeds** | **bool** | Box 11a, Whether aggregate gross proceeds in 1f are qualifying stablecoins | [optional] 
**nft_proceeds** | **bool** | Box 11a, Whether aggregate gross proceeds in 1f are specified Non-Fungible Tokens (NFTs) | [optional] 
**number_of_transactions** | **float** | Box 11b, The number of transactions if aggregate gross proceeds in 11a are qualifying stablecoins or specified NFTs | [optional] 
**first_sale_proceeds** | **float** | Box 11c, For reporting the sale of specified NFTs, amount of the gross proceeds that are attributable to first sales by creator or minter, not entered in Box 1f | [optional] 
**units_transferred_in** | **str** | Box 12a, The number of units transferred into custodial account, up to 18 decimal places | [optional] 
**transfer_in_date** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**state_and_local** | [**List[StateAndLocalTaxWithholding]**](StateAndLocalTaxWithholding.md) | Boxes 14-16, State and Local tax withholding | [optional] 

## Example

```python
from openapi_client.models.digital_asset_detail import DigitalAssetDetail

# TODO update the JSON string below
json = "{}"
# create an instance of DigitalAssetDetail from a JSON string
digital_asset_detail_instance = DigitalAssetDetail.from_json(json)
# print the JSON string representation of the object
print(DigitalAssetDetail.to_json())

# convert the object into a dict
digital_asset_detail_dict = digital_asset_detail_instance.to_dict()
# create an instance of DigitalAssetDetail from a dict
digital_asset_detail_from_dict = DigitalAssetDetail.from_dict(digital_asset_detail_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


