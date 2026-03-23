

# Form1042Agent

One of various persons or businesses involved in Form 1042-S reporting. Use   * `tin` for     * Box 12a, Withholding Agent EIN,     * Box 13e, Recipient U.S. TIN,     * Box 14b, Primary Withholding Agent EIN,     * Box 15a, Intermediary or flow-through entity EIN,     * Box 16b, Payer TIN   * `individualName` or `businessName` for     * Box 12d, Withholding Agent name,     * Box 13a, Recipient name,     * Box 14a, Primary Withholding Agent name,     * Box 15d, Intermediary or flow-through entity name,     * Box 16a, Payer name   * `address.country` for     * Box 12f, Withholding Agent Country code,     * Box 13b, Recipient Country code,     * Box 15f, Intermediary or flow-through entity Country code   * `address` for     * Boxes 12h-i, Withholding Agent Address,     * Boxes 13c-d, Recipient Address,     * Boxes 15h-i, Intermediary or flow-through entity Address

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



