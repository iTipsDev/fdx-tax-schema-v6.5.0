# Form1042Recipient

Recipient for Form 1042-S, Boxes 13a-j, 13l

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**tin** | **str** | Issuer or recipient Tax Identification Number. The issuer TIN should normally not be truncated or masked. The recipient TIN may be truncated or masked on this recipient copy (though the full TIN will be filed on IRS copy). Usually EIN for issuer and SSN for recipient | [optional] 
**party_type** | [**TaxPartyType**](TaxPartyType.md) |  | [optional] 
**individual_name** | [**IndividualName**](IndividualName.md) |  | [optional] 
**business_name** | [**BusinessName**](BusinessName.md) |  | [optional] 
**address** | [**Address**](Address.md) |  | [optional] 
**phone** | [**TelephoneNumberPlusExtension**](TelephoneNumberPlusExtension.md) |  | [optional] 
**email** | **str** | Issuer or recipient email address. (Additional information, not part of IRS forms) | [optional] 
**ch3_status_code** | **str** | Ch. 3 status code,   * Box 12b, Withholding Agent,   * Box 13f, Recipient,   * Box 15b, Intermediary or flow-through entity,   * Box 16d, Payer | [optional] 
**ch4_status_code** | **str** | Ch. 4 status code,   * Box 12c, Withholding Agent,   * Box 13g, Recipient,   * Box 15c, Intermediary or flow-through entity,   * Box 16e, Payer | [optional] 
**giin** | **str** | Agent&#39;s Global Intermediary Identification Number (GIIN),   * Box 12e, Withholding Agent,   * Box 13h, Recipient,   * Box 15e, Intermediary or flow-through entity,   * Box 16c, Payer | [optional] 
**foreign_tin** | **str** | Foreign tax identification number, if any,   * Box 12g, Withholding Agent,   * Box 13i, Recipient,   * Box 15g, Intermediary or flow-through entity | [optional] 
**lob_code** | **str** | Box 13j, Recipient&#39;s LOB code, if any | [optional] 
**date_of_birth** | **date** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 

## Example

```python
from openapi_client.models.form1042_recipient import Form1042Recipient

# TODO update the JSON string below
json = "{}"
# create an instance of Form1042Recipient from a JSON string
form1042_recipient_instance = Form1042Recipient.from_json(json)
# print the JSON string representation of the object
print(Form1042Recipient.to_json())

# convert the object into a dict
form1042_recipient_dict = form1042_recipient_instance.to_dict()
# create an instance of Form1042Recipient from a dict
form1042_recipient_from_dict = Form1042Recipient.from_dict(form1042_recipient_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


