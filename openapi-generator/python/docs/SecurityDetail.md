# SecurityDetail

Tax information for a single security transaction. If reported on Form 1099-DA, use Tax1099Da and DigitalAssetDetail instead

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**multiple** | **bool** | This transaction represents multiple transactions reported on a separate statement under Exception 2. Code M is shown on Form 8949 column (f) | [optional] 
**incomplete** | **bool** | This transaction is known to contain incomplete information | [optional] 
**exception1** | **bool** | This transaction is to be reported on Form 1040 Schedule D, either line 1a for short-term transactions or line 8a for long-term transactions | [optional] 
**tax_statement_id** | **str** | Value for a unique identifier | [optional] 
**cusip** | **str** | CUSIP number | [optional] 
**checkbox_on_form8949** | **str** | Applicable checkbox on Form 8949. Use code &#x60;A&#x60;, &#x60;B&#x60;, &#x60;D&#x60;, &#x60;E&#x60;, or &#x60;X&#x60; | [optional] 
**security_name** | **str** | Security name | [optional] 
**number_of_shares** | **float** | Number of shares | [optional] 
**sale_description** | **str** | Box 1a, Description of property | [optional] 
**date_acquired** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**various_dates_acquired** | **bool** | Box 1b, whether Form 8949 should reflect various acquisition dates | [optional] 
**date_of_sale** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**sales_price** | **float** | Box 1d, Proceeds (not price per share) | [optional] 
**accrued_market_discount** | **float** | Box 1f, Accrued market discount | [optional] 
**adjustment_codes** | [**List[CodeAmount]**](CodeAmount.md) | Other adjustments (code and amount) | [optional] 
**cost_basis** | **float** | Box 1e, Cost or other basis | [optional] 
**corrected_cost_basis** | **float** | Corrected cost basis. May be supplied in lieu of adjustmentCode code B. If both adjustmentCodes and correctedCostBasis are supplied, costBasis plus adjustmentCode B should equal correctedCostBasis | [optional] 
**wash_sale_loss_disallowed** | **float** | Box 1g, Wash sale loss disallowed | [optional] 
**long_or_short** | [**SaleTermType**](SaleTermType.md) |  | [optional] 
**ordinary** | **bool** | Box 2, Ordinary | [optional] 
**collectible** | **bool** | Box 3, Collectibles | [optional] 
**qof** | **bool** | Box 3, Qualified Opportunity Fund (QOF) | [optional] 
**federal_tax_withheld** | **float** | Box 4, Federal income tax withheld | [optional] 
**noncovered_security** | **bool** | Box 5, Noncovered security | [optional] 
**gross_or_net** | [**SaleProceedsType**](SaleProceedsType.md) |  | [optional] 
**loss_not_allowed** | **bool** | Box 7, Loss not allowed based on proceeds | [optional] 
**basis_reported** | **bool** | Box 12, Basis reported to IRS | [optional] 
**state_and_local** | [**List[StateAndLocalTaxWithholding]**](StateAndLocalTaxWithholding.md) | Boxes 14-16, State and Local tax withholding | [optional] 
**foreign_account_tax_compliance** | **bool** | Foreign account tax compliance | [optional] 
**expired_option** | [**ExpiredOptionType**](ExpiredOptionType.md) |  | [optional] 
**investment_sale_type** | [**InvestmentSaleType**](InvestmentSaleType.md) |  | [optional] 

## Example

```python
from openapi_client.models.security_detail import SecurityDetail

# TODO update the JSON string below
json = "{}"
# create an instance of SecurityDetail from a JSON string
security_detail_instance = SecurityDetail.from_json(json)
# print the JSON string representation of the object
print(SecurityDetail.to_json())

# convert the object into a dict
security_detail_dict = security_detail_instance.to_dict()
# create an instance of SecurityDetail from a dict
security_detail_from_dict = SecurityDetail.from_dict(security_detail_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


