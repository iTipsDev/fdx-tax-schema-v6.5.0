# Form1042Agent

One of various persons or businesses involved in Form 1042-S reporting. Use   * `tin` for     * Box 12a, Withholding Agent EIN,     * Box 13e, Recipient U.S. TIN,     * Box 14b, Primary Withholding Agent EIN,     * Box 15a, Intermediary or flow-through entity EIN,     * Box 16b, Payer TIN   * `individualName` or `businessName` for     * Box 12d, Withholding Agent name,     * Box 13a, Recipient name,     * Box 14a, Primary Withholding Agent name,     * Box 15d, Intermediary or flow-through entity name,     * Box 16a, Payer name   * `address.country` for     * Box 12f, Withholding Agent Country code,     * Box 13b, Recipient Country code,     * Box 15f, Intermediary or flow-through entity Country code   * `address` for     * Boxes 12h-i, Withholding Agent Address,     * Boxes 13c-d, Recipient Address,     * Boxes 15h-i, Intermediary or flow-through entity Address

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

## Example

```python
from openapi_client.models.form1042_agent import Form1042Agent

# TODO update the JSON string below
json = "{}"
# create an instance of Form1042Agent from a JSON string
form1042_agent_instance = Form1042Agent.from_json(json)
# print the JSON string representation of the object
print(Form1042Agent.to_json())

# convert the object into a dict
form1042_agent_dict = form1042_agent_instance.to_dict()
# create an instance of Form1042Agent from a dict
form1042_agent_from_dict = Form1042Agent.from_dict(form1042_agent_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


