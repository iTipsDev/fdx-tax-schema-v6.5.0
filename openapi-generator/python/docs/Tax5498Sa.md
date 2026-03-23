# Tax5498Sa

HSA, Archer MSA, or Medicare Advantage (MA) MSA Information, from TRUSTEE (1st-2nd boxes as issuer) to PARTICIPANT (3rd-4th boxes as recipient)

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
**msa_contributions** | **float** | Box 1, Employee or self-employed person&#39;s Archer MSA contributions made in current and following years for current year | [optional] 
**total_contributions** | **float** | Box 2, Total contributions made in current year | [optional] 
**total_post_year_end** | **float** | Box 3, Total HSA or Archer MSA contributions made in following year for current year | [optional] 
**rollover_contributions** | **float** | Box 4, Rollover contributions | [optional] 
**fair_market_value** | **float** | Box 5, Fair market value of HSA, Archer MSA, or Medicare Advantage (MA) MSA | [optional] 
**hsa** | **bool** | Box 6a, HSA | [optional] 
**archer** | **bool** | Box 6b, Archer MSA | [optional] 
**ma_msa** | **bool** | Box 6c, Medicare Advantage (MA) MSA | [optional] 

## Example

```python
from openapi_client.models.tax5498_sa import Tax5498Sa

# TODO update the JSON string below
json = "{}"
# create an instance of Tax5498Sa from a JSON string
tax5498_sa_instance = Tax5498Sa.from_json(json)
# print the JSON string representation of the object
print(Tax5498Sa.to_json())

# convert the object into a dict
tax5498_sa_dict = tax5498_sa_instance.to_dict()
# create an instance of Tax5498Sa from a dict
tax5498_sa_from_dict = Tax5498Sa.from_dict(tax5498_sa_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


