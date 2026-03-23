

# TaxParty

Legal entity for issuer or recipient, used across all tax forms

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**tin** | **String** | Issuer or recipient Tax Identification Number. The issuer TIN should normally not be truncated or masked. The recipient TIN may be truncated or masked on this recipient copy (though the full TIN will be filed on IRS copy). Usually EIN for issuer and SSN for recipient |  [optional] |
|**partyType** | **TaxPartyType** |  |  [optional] |
|**individualName** | [**IndividualName**](IndividualName.md) |  |  [optional] |
|**businessName** | [**BusinessName**](BusinessName.md) |  |  [optional] |
|**address** | [**Address**](Address.md) |  |  [optional] |
|**phone** | [**TelephoneNumberPlusExtension**](TelephoneNumberPlusExtension.md) |  |  [optional] |
|**email** | **String** | Issuer or recipient email address. (Additional information, not part of IRS forms) |  [optional] |



