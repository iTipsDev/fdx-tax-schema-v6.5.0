# OpenapiClient::SecurityDetail

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **multiple** | **Boolean** | This transaction represents multiple transactions reported on a separate statement under Exception 2. Code M is shown on Form 8949 column (f) | [optional] |
| **incomplete** | **Boolean** | This transaction is known to contain incomplete information | [optional] |
| **exception1** | **Boolean** | This transaction is to be reported on Form 1040 Schedule D, either line 1a for short-term transactions or line 8a for long-term transactions | [optional] |
| **tax_statement_id** | **String** | Value for a unique identifier | [optional] |
| **cusip** | **String** | CUSIP number | [optional] |
| **checkbox_on_form8949** | **String** | Applicable checkbox on Form 8949. Use code &#x60;A&#x60;, &#x60;B&#x60;, &#x60;D&#x60;, &#x60;E&#x60;, or &#x60;X&#x60; | [optional] |
| **security_name** | **String** | Security name | [optional] |
| **number_of_shares** | **Float** | Number of shares | [optional] |
| **sale_description** | **String** | Box 1a, Description of property | [optional] |
| **date_acquired** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |
| **various_dates_acquired** | **Boolean** | Box 1b, whether Form 8949 should reflect various acquisition dates | [optional] |
| **date_of_sale** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |
| **sales_price** | **Float** | Box 1d, Proceeds (not price per share) | [optional] |
| **accrued_market_discount** | **Float** | Box 1f, Accrued market discount | [optional] |
| **adjustment_codes** | [**Array&lt;CodeAmount&gt;**](CodeAmount.md) | Other adjustments (code and amount) | [optional] |
| **cost_basis** | **Float** | Box 1e, Cost or other basis | [optional] |
| **corrected_cost_basis** | **Float** | Corrected cost basis. May be supplied in lieu of adjustmentCode code B. If both adjustmentCodes and correctedCostBasis are supplied, costBasis plus adjustmentCode B should equal correctedCostBasis | [optional] |
| **wash_sale_loss_disallowed** | **Float** | Box 1g, Wash sale loss disallowed | [optional] |
| **long_or_short** | [**SaleTermType**](SaleTermType.md) |  | [optional] |
| **ordinary** | **Boolean** | Box 2, Ordinary | [optional] |
| **collectible** | **Boolean** | Box 3, Collectibles | [optional] |
| **qof** | **Boolean** | Box 3, Qualified Opportunity Fund (QOF) | [optional] |
| **federal_tax_withheld** | **Float** | Box 4, Federal income tax withheld | [optional] |
| **noncovered_security** | **Boolean** | Box 5, Noncovered security | [optional] |
| **gross_or_net** | [**SaleProceedsType**](SaleProceedsType.md) |  | [optional] |
| **loss_not_allowed** | **Boolean** | Box 7, Loss not allowed based on proceeds | [optional] |
| **basis_reported** | **Boolean** | Box 12, Basis reported to IRS | [optional] |
| **state_and_local** | [**Array&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 14-16, State and Local tax withholding | [optional] |
| **foreign_account_tax_compliance** | **Boolean** | Foreign account tax compliance | [optional] |
| **expired_option** | [**ExpiredOptionType**](ExpiredOptionType.md) |  | [optional] |
| **investment_sale_type** | [**InvestmentSaleType**](InvestmentSaleType.md) |  | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::SecurityDetail.new(
  multiple: null,
  incomplete: null,
  exception1: null,
  tax_statement_id: null,
  cusip: null,
  checkbox_on_form8949: null,
  security_name: null,
  number_of_shares: null,
  sale_description: null,
  date_acquired: Wed Jul 14 18:00:00 MDT 2021,
  various_dates_acquired: null,
  date_of_sale: Wed Jul 14 18:00:00 MDT 2021,
  sales_price: null,
  accrued_market_discount: null,
  adjustment_codes: null,
  cost_basis: null,
  corrected_cost_basis: null,
  wash_sale_loss_disallowed: null,
  long_or_short: null,
  ordinary: null,
  collectible: null,
  qof: null,
  federal_tax_withheld: null,
  noncovered_security: null,
  gross_or_net: null,
  loss_not_allowed: null,
  basis_reported: null,
  state_and_local: null,
  foreign_account_tax_compliance: null,
  expired_option: null,
  investment_sale_type: null
)
```

