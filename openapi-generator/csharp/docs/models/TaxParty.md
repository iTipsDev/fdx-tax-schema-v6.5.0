# Org.OpenAPITools.Model.TaxParty
Legal entity for issuer or recipient, used across all tax forms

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

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

