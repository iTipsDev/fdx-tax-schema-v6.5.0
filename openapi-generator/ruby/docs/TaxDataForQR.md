# OpenapiClient::TaxDataForQR

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **business_income_statement** | [**BusinessIncomeStatement**](BusinessIncomeStatement.md) |  | [optional] |
| **cryptocurrency_tax_statement** | [**CryptocurrencyTaxStatement**](CryptocurrencyTaxStatement.md) |  | [optional] |
| **farm_income_statement** | [**FarmIncomeStatement**](FarmIncomeStatement.md) |  | [optional] |
| **farm_rental_income_statement** | [**FarmRentalIncomeStatement**](FarmRentalIncomeStatement.md) |  | [optional] |
| **rental_income_statement** | [**RentalIncomeStatement**](RentalIncomeStatement.md) |  | [optional] |
| **royalty_income_statement** | [**RoyaltyIncomeStatement**](RoyaltyIncomeStatement.md) |  | [optional] |
| **tax1041_k1** | [**Tax1041K1**](Tax1041K1.md) |  | [optional] |
| **tax1042_s** | [**Tax1042S**](Tax1042S.md) |  | [optional] |
| **tax1065_k1** | [**Tax1065K1**](Tax1065K1.md) |  | [optional] |
| **tax1065_k3** | [**Tax1065K3**](Tax1065K3.md) |  | [optional] |
| **tax1095_a** | [**Tax1095A**](Tax1095A.md) |  | [optional] |
| **tax1095_b** | [**Tax1095B**](Tax1095B.md) |  | [optional] |
| **tax1095_c** | [**Tax1095C**](Tax1095C.md) |  | [optional] |
| **tax1097_btc** | [**Tax1097Btc**](Tax1097Btc.md) |  | [optional] |
| **tax1098** | [**Tax1098**](Tax1098.md) |  | [optional] |
| **tax1098_c** | [**Tax1098C**](Tax1098C.md) |  | [optional] |
| **tax1098_e** | [**Tax1098E**](Tax1098E.md) |  | [optional] |
| **tax1098_ma** | [**Tax1098Ma**](Tax1098Ma.md) |  | [optional] |
| **tax1098_q** | [**Tax1098Q**](Tax1098Q.md) |  | [optional] |
| **tax1098_t** | [**Tax1098T**](Tax1098T.md) |  | [optional] |
| **tax1099_a** | [**Tax1099A**](Tax1099A.md) |  | [optional] |
| **tax1099_b** | [**Tax1099B**](Tax1099B.md) |  | [optional] |
| **tax1099_c** | [**Tax1099C**](Tax1099C.md) |  | [optional] |
| **tax1099_cap** | [**Tax1099Cap**](Tax1099Cap.md) |  | [optional] |
| **tax1099_consolidated_statement** | [**Tax1099ConsolidatedStatement**](Tax1099ConsolidatedStatement.md) |  | [optional] |
| **tax1099_da** | [**Tax1099Da**](Tax1099Da.md) |  | [optional] |
| **tax1099_div** | [**Tax1099Div**](Tax1099Div.md) |  | [optional] |
| **tax1099_g** | [**Tax1099G**](Tax1099G.md) |  | [optional] |
| **tax1099_h** | [**Tax1099H**](Tax1099H.md) |  | [optional] |
| **tax1099_int** | [**Tax1099Int**](Tax1099Int.md) |  | [optional] |
| **tax1099_k** | [**Tax1099K**](Tax1099K.md) |  | [optional] |
| **tax1099_ls** | [**Tax1099Ls**](Tax1099Ls.md) |  | [optional] |
| **tax1099_ltc** | [**Tax1099Ltc**](Tax1099Ltc.md) |  | [optional] |
| **tax1099_misc** | [**Tax1099Misc**](Tax1099Misc.md) |  | [optional] |
| **tax1099_nec** | [**Tax1099Nec**](Tax1099Nec.md) |  | [optional] |
| **tax1099_oid** | [**Tax1099Oid**](Tax1099Oid.md) |  | [optional] |
| **tax1099_patr** | [**Tax1099Patr**](Tax1099Patr.md) |  | [optional] |
| **tax1099_q** | [**Tax1099Q**](Tax1099Q.md) |  | [optional] |
| **tax1099_qa** | [**Tax1099Qa**](Tax1099Qa.md) |  | [optional] |
| **tax1099_r** | [**Tax1099R**](Tax1099R.md) |  | [optional] |
| **tax1099_s** | [**Tax1099S**](Tax1099S.md) |  | [optional] |
| **tax1099_sa** | [**Tax1099Sa**](Tax1099Sa.md) |  | [optional] |
| **tax1099_sb** | [**Tax1099Sb**](Tax1099Sb.md) |  | [optional] |
| **tax1120_sk1** | [**Tax1120SK1**](Tax1120SK1.md) |  | [optional] |
| **tax2439** | [**Tax2439**](Tax2439.md) |  | [optional] |
| **tax3921** | [**Tax3921**](Tax3921.md) |  | [optional] |
| **tax3922** | [**Tax3922**](Tax3922.md) |  | [optional] |
| **tax5227_k1** | [**Tax5227K1**](Tax5227K1.md) |  | [optional] |
| **tax5498** | [**Tax5498**](Tax5498.md) |  | [optional] |
| **tax5498_esa** | [**Tax5498Esa**](Tax5498Esa.md) |  | [optional] |
| **tax5498_qa** | [**Tax5498Qa**](Tax5498Qa.md) |  | [optional] |
| **tax5498_sa** | [**Tax5498Sa**](Tax5498Sa.md) |  | [optional] |
| **tax_w2** | [**TaxW2**](TaxW2.md) |  | [optional] |
| **tax_w2_c** | [**TaxW2C**](TaxW2C.md) |  | [optional] |
| **tax_w2_g** | [**TaxW2G**](TaxW2G.md) |  | [optional] |
| **tax_refund_direct_deposit** | [**TaxRefundDirectDeposit**](TaxRefundDirectDeposit.md) |  | [optional] |
| **version** | [**FdxVersion**](FdxVersion.md) |  | [optional] |
| **software_id** | **String** | The FDX registration ID of company or software generating this tax data | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::TaxDataForQR.new(
  business_income_statement: null,
  cryptocurrency_tax_statement: null,
  farm_income_statement: null,
  farm_rental_income_statement: null,
  rental_income_statement: null,
  royalty_income_statement: null,
  tax1041_k1: null,
  tax1042_s: null,
  tax1065_k1: null,
  tax1065_k3: null,
  tax1095_a: null,
  tax1095_b: null,
  tax1095_c: null,
  tax1097_btc: null,
  tax1098: null,
  tax1098_c: null,
  tax1098_e: null,
  tax1098_ma: null,
  tax1098_q: null,
  tax1098_t: null,
  tax1099_a: null,
  tax1099_b: null,
  tax1099_c: null,
  tax1099_cap: null,
  tax1099_consolidated_statement: null,
  tax1099_da: null,
  tax1099_div: null,
  tax1099_g: null,
  tax1099_h: null,
  tax1099_int: null,
  tax1099_k: null,
  tax1099_ls: null,
  tax1099_ltc: null,
  tax1099_misc: null,
  tax1099_nec: null,
  tax1099_oid: null,
  tax1099_patr: null,
  tax1099_q: null,
  tax1099_qa: null,
  tax1099_r: null,
  tax1099_s: null,
  tax1099_sa: null,
  tax1099_sb: null,
  tax1120_sk1: null,
  tax2439: null,
  tax3921: null,
  tax3922: null,
  tax5227_k1: null,
  tax5498: null,
  tax5498_esa: null,
  tax5498_qa: null,
  tax5498_sa: null,
  tax_w2: null,
  tax_w2_c: null,
  tax_w2_g: null,
  tax_refund_direct_deposit: null,
  version: null,
  software_id: null
)
```

