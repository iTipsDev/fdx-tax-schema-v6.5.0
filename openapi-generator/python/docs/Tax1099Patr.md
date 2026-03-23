# Tax1099Patr

Taxable Distributions Received From Cooperatives, from PAYER (1st-2nd boxes as issuer) to RECIPIENT (3rd-4th boxes)

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**tax_year** | **int** | The four-digit year for which a tax form applies. FDX Tax data API was completed with v3.0 in fall of 2018 | [optional] 
**corrected** | **bool** | True to indicate this is a corrected tax form | [optional] 
**account_id** | **str** | Value for a unique identifier | [optional] 
**tax_form_id** | **str** | Value for a unique identifier | [optional] 
**tax_form_date** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 
**additional_information** | **str** | Additional explanation text or content about this tax form | [optional] 
**tax_form_type** | [**TaxFormType**](TaxFormType.md) |  | [optional] 
**issuer** | [**TaxParty**](TaxParty.md) |  | [optional] 
**recipient** | [**TaxParty**](TaxParty.md) |  | [optional] 
**attributes** | [**List[TaxFormAttribute]**](TaxFormAttribute.md) | Additional attributes for this tax form when defined fields are not available. Some specific additional attributes already defined by providers: Fields required by [IRS FIRE](https://www.irs.gov/e-file-providers/filing-information-returns-electronically-fire): Name Control, Type of Identification Number (EIN, SSN, ITIN, ATIN). (ATIN is tax ID number for pending adoptions.) Tax form provider field for taxpayer notification: Recipient Email Address. | [optional] 
**error** | [**Error**](Error.md) |  | [optional] 
**links** | [**HateoasLinks**](HateoasLinks.md) |  | [optional] 
**account_number** | **str** | Account number | [optional] 
**patronage_dividends** | **float** | Box 1, Patronage dividends | [optional] 
**nonpatronage_distributions** | **float** | Box 2, Nonpatronage distributions | [optional] 
**per_unit_retain_allocations** | **float** | Box 3, Per-unit retain allocations | [optional] 
**federal_tax_withheld** | **float** | Box 4, Federal income tax withheld | [optional] 
**redemption** | **float** | Box 5, Redemption of nonqualified notices and retain allocations | [optional] 
**section199_deduction** | **float** | Box 6, Section 199A(g) deduction | [optional] 
**qualified_payments** | **float** | Box 7, Qualified payments | [optional] 
**section199_qualified_items** | **float** | Box 8, Section 199A(a) qualified items | [optional] 
**section199_sstb_items** | **float** | Box 9, Section 199A(a) SSTB (Specified Service Trade or Business) items | [optional] 
**investment_credit** | **float** | Box 10, Investment credit | [optional] 
**work_opportunity_credit** | **float** | Box 11, Work opportunity credit | [optional] 
**other_credits_and_deductions** | **float** | Box 12, Other credits and deductions | [optional] 
**specified_coop** | **bool** | Box 13, Specified Cooperative | [optional] 
**state_and_local** | [**StateAndLocalTaxWithholding**](StateAndLocalTaxWithholding.md) |  | [optional] 
**second_tin_notice** | **bool** | Second TIN Notice | [optional] 

## Example

```python
from openapi_client.models.tax1099_patr import Tax1099Patr

# TODO update the JSON string below
json = "{}"
# create an instance of Tax1099Patr from a JSON string
tax1099_patr_instance = Tax1099Patr.from_json(json)
# print the JSON string representation of the object
print(Tax1099Patr.to_json())

# convert the object into a dict
tax1099_patr_dict = tax1099_patr_instance.to_dict()
# create an instance of Tax1099Patr from a dict
tax1099_patr_from_dict = Tax1099Patr.from_dict(tax1099_patr_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


