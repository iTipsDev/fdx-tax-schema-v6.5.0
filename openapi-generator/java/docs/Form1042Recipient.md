

# Form1042Recipient

Recipient for Form 1042-S, Boxes 13a-j, 13l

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
|**ch3StatusCode** | **String** | Ch. 3 status code,   * Box 12b, Withholding Agent,   * Box 13f, Recipient,   * Box 15b, Intermediary or flow-through entity,   * Box 16d, Payer |  [optional] |
|**ch4StatusCode** | **String** | Ch. 4 status code,   * Box 12c, Withholding Agent,   * Box 13g, Recipient,   * Box 15c, Intermediary or flow-through entity,   * Box 16e, Payer |  [optional] |
|**giin** | **String** | Agent&#39;s Global Intermediary Identification Number (GIIN),   * Box 12e, Withholding Agent,   * Box 13h, Recipient,   * Box 15e, Intermediary or flow-through entity,   * Box 16c, Payer |  [optional] |
|**foreignTin** | **String** | Foreign tax identification number, if any,   * Box 12g, Withholding Agent,   * Box 13i, Recipient,   * Box 15g, Intermediary or flow-through entity |  [optional] |
|**lobCode** | **String** | Box 13j, Recipient&#39;s LOB code, if any |  [optional] |
|**dateOfBirth** | **LocalDate** | ISO 8601 full-date in format &#39;YYYY-MM-DD&#39; according to [IETF RFC 3339](https://datatracker.ietf.org/doc/html/rfc3339.html#section-5.6) |  [optional] |



