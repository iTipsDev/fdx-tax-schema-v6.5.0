# Org.OpenAPITools.Model.Form1042Recipient
Recipient for Form 1042-S, Boxes 13a-j, 13l

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Tin** | **string** | Issuer or recipient Tax Identification Number. The issuer TIN should normally not be truncated or masked. The recipient TIN may be truncated or masked on this recipient copy (though the full TIN will be filed on IRS copy). Usually EIN for issuer and SSN for recipient | [optional] 
**PartyType** | **TaxPartyType** |  | [optional] 
**IndividualName** | [**IndividualName**](IndividualName.md) |  | [optional] 
**BusinessName** | [**BusinessName**](BusinessName.md) |  | [optional] 
**Address** | [**Address**](Address.md) |  | [optional] 
**Phone** | [**TelephoneNumberPlusExtension**](TelephoneNumberPlusExtension.md) |  | [optional] 
**Email** | **string** | Issuer or recipient email address. (Additional information, not part of IRS forms) | [optional] 
**Ch3StatusCode** | **string** | Ch. 3 status code,   * Box 12b, Withholding Agent,   * Box 13f, Recipient,   * Box 15b, Intermediary or flow-through entity,   * Box 16d, Payer | [optional] 
**Ch4StatusCode** | **string** | Ch. 4 status code,   * Box 12c, Withholding Agent,   * Box 13g, Recipient,   * Box 15c, Intermediary or flow-through entity,   * Box 16e, Payer | [optional] 
**Giin** | **string** | Agent&#39;s Global Intermediary Identification Number (GIIN),   * Box 12e, Withholding Agent,   * Box 13h, Recipient,   * Box 15e, Intermediary or flow-through entity,   * Box 16c, Payer | [optional] 
**ForeignTin** | **string** | Foreign tax identification number, if any,   * Box 12g, Withholding Agent,   * Box 13i, Recipient,   * Box 15g, Intermediary or flow-through entity | [optional] 
**LobCode** | **string** | Box 13j, Recipient&#39;s LOB code, if any | [optional] 
**DateOfBirth** | **DateOnly** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

