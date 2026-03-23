# OpenapiClient::K1OtherIncome

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **remic_taxable_income** | **Float** | Real Estate Mortgage Investment Conduit (REMIC) taxable income (loss) included in 1065 K-1 box 11 code A or 1120-S K-1 box 10 code A | [optional] |
| **remic_excess_inclusion** | **Float** | Real Estate Mortgage Investment Conduit (REMIC) excess inclusion included in 1065 K-1 box 11 code A or 1120-S K-1 box 10 code A | [optional] |
| **remic_section212** | **Float** | Real Estate Mortgage Investment Conduit (REMIC) section 212 expenses included in 1065 K-1 box 11 code A or 1120-S K-1 box 10 code A | [optional] |
| **recoveries** | **Float** | Recoveries of tax benefit items | [optional] |
| **gambling_winnings** | **Float** | Gambling winnings included in 1065 K-1 box 11 code F or 1120-S K-1 box 10 code I | [optional] |
| **gambling_losses** | **Float** | Gambling losses included in 1065 K-1 box 11 code F or 1120-S K-1 box 10 code I | [optional] |
| **section751b** | **Float** | Section 751(b) receivables, inventory | [optional] |
| **specially_allocated_ordinary** | **Float** | Specially allocated ordinary gain (loss) included in 1065 K-1 box 11 code F or 1120-S K-1 box 10 code I | [optional] |
| **specially_allocated_short_term** | **Float** | Specially allocated net short-term capital gain (loss) included in 1065 K-1 box 11 code F or 1120-S K-1 box 10 code I | [optional] |
| **specially_allocated_long_term** | **Float** | Specially allocated net long-term capital gain (loss) included in 1065 K-1 box 11 code F or 1120-S K-1 box 10 code I | [optional] |
| **specially_allocated28_percent** | **Float** | Specially allocated 28% rate included in net long-term gain (loss) included in 1065 K-1 box 11 code F or 1120-S K-1 box 10 code I | [optional] |

## Example

```ruby
require 'openapi_client'

instance = OpenapiClient::K1OtherIncome.new(
  remic_taxable_income: null,
  remic_excess_inclusion: null,
  remic_section212: null,
  recoveries: null,
  gambling_winnings: null,
  gambling_losses: null,
  section751b: null,
  specially_allocated_ordinary: null,
  specially_allocated_short_term: null,
  specially_allocated_long_term: null,
  specially_allocated28_percent: null
)
```

