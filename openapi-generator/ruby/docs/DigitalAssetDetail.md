# OpenapiClient::DigitalAssetDetail

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **adjustment_codes** | [**Array&lt;CodeAmount&gt;**](CodeAmount.md) | Other adjustments (code and amount) | [optional] |
| **incomplete** | **Boolean** | This transaction is known to contain incomplete information | [optional] |
| **exception1** | **Boolean** | This transaction is to be reported on Form 1040 Schedule D, either line 1a for short-term transactions or line 8a for long-term transactions | [optional] |
| **tax_statement_id** | **String** | Value for a unique identifier | [optional] |
| **multiple** | **Boolean** | This transaction represents multiple transactions reported on a separate statement under Exception 2. Code M is shown on Form 8949 column (f) | [optional] |
| **cusip** | **String** | CUSIP number or other applicable ID number of the digital asset | [optional] |
| **checkbox_on_form8949** | **String** | Applicable checkbox on Form 8949. Use code &#x60;G&#x60;, &#x60;H&#x60;, &#x60;J&#x60;, &#x60;K&#x60; or &#x60;Y&#x60;. | [optional] |
| **digital_asset_code** | **String** | Box 1a, Code for digital asset. The 9 alphanumeric characters of the Digital Token Identification Foundation (DTIF) code associated with the name of the digital asset shown in box 1b for which the amounts are being reported. If the digital asset is not registered with DTIF, enter &#x60;999999999&#x60; | [optional][default to &#39;999999999&#39;] |
| **digital_asset_name** | **String** | Box 1b, Name of digital asset as registered with the Digital Token Identification Foundation (DTIF) for the digital asset code in box 1a | [optional] |
| **units** | **String** | Box 1c, Number of digital asset units sold, exchanged or disposed of in the transaction up to 18 decimal places | [optional] |
| **date_acquired** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |
| **various_dates_acquired** | **Boolean** | Whether Form 8949 should reflect various acquisition dates | [optional] |
| **date_of_sale** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |
| **proceeds** | **Float** | Box 1f, Total proceeds (not price per unit) | [optional] |
| **cost_basis** | **Float** | Box 1g, Cost or other basis | [optional] |
| **accrued_market_discount** | **Float** | Box 1h, Amount of accrued market discount | [optional] |
| **wash_sale_loss_disallowed** | **Float** | Box 1i, Wash sale loss disallowed | [optional] |
| **basis_reported** | **Boolean** | Box 2, Whether basis was reported to IRS | [optional] |
| **gross_or_net** | [**SaleProceedsType**](SaleProceedsType.md) |  | [optional] |
| **qof** | **Boolean** | Box 3b, Proceeds from Qualified Opportunity Fund (QOF) | [optional] |
| **federal_tax_withheld** | **Float** | Box 4, Federal income tax withheld | [optional] |
| **loss_not_allowed** | **Boolean** | Box 5, True if loss is not allowed based on proceeds | [optional] |
| **long_or_short** | [**SaleTermType**](SaleTermType.md) |  | [optional] |
| **ordinary** | **Boolean** | Box 6, Whether gain or loss was Ordinary | [optional] |
| **cash** | **Boolean** | Box 7, Whether proceeds in 1f are only cash | [optional] |
| **customer_information** | **Boolean** | Box 8, Whether broker relied on customer-provided acquisition information | [optional] |
| **noncovered_security** | **Boolean** | Box 9, Whether digital asset is a noncovered security | [optional] |
| **stablecoin_proceeds** | **Boolean** | Box 11a, Whether aggregate gross proceeds in 1f are qualifying stablecoins | [optional] |
| **nft_proceeds** | **Boolean** | Box 11a, Whether aggregate gross proceeds in 1f are specified Non-Fungible Tokens (NFTs) | [optional] |
| **number_of_transactions** | **Float** | Box 11b, The number of transactions if aggregate gross proceeds in 11a are qualifying stablecoins or specified NFTs | [optional] |
| **first_sale_proceeds** | **Float** | Box 11c, For reporting the sale of specified NFTs, amount of the gross proceeds that are attributable to first sales by creator or minter, not entered in Box 1f | [optional] |
| **units_transferred_in** | **String** | Box 12a, The number of units transferred into custodial account, up to 18 decimal places | [optional] |
| **transfer_in_date** | **Date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] |
| **state_and_local** | [**Array&lt;StateAndLocalTaxWithholding&gt;**](StateAndLocalTaxWithholding.md) | Boxes 14-16, State and Local tax withholding | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::DigitalAssetDetail.new(
  adjustment_codes: null,
  incomplete: null,
  exception1: null,
  tax_statement_id: null,
  multiple: null,
  cusip: null,
  checkbox_on_form8949: null,
  digital_asset_code: null,
  digital_asset_name: null,
  units: null,
  date_acquired: Wed Jul 14 18:00:00 MDT 2021,
  various_dates_acquired: null,
  date_of_sale: Wed Jul 14 18:00:00 MDT 2021,
  proceeds: null,
  cost_basis: null,
  accrued_market_discount: null,
  wash_sale_loss_disallowed: null,
  basis_reported: null,
  gross_or_net: null,
  qof: null,
  federal_tax_withheld: null,
  loss_not_allowed: null,
  long_or_short: null,
  ordinary: null,
  cash: null,
  customer_information: null,
  noncovered_security: null,
  stablecoin_proceeds: null,
  nft_proceeds: null,
  number_of_transactions: null,
  first_sale_proceeds: null,
  units_transferred_in: null,
  transfer_in_date: Wed Jul 14 18:00:00 MDT 2021,
  state_and_local: null
)
```

