# Org.OpenAPITools.Model.TaxStatement
Tax statement containing one or more tax forms

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**TaxYear** | **int** | The four-digit year for which a tax form applies. FDX Tax data API was completed with v3.0 in fall of 2018 | [optional] 
**TaxStatementId** | **string** | Value for a unique identifier | [optional] 
**Issuer** | [**TaxParty**](TaxParty.md) |  | [optional] 
**Recipient** | [**TaxParty**](TaxParty.md) |  | [optional] 
**TaxDataType** | **TaxDataType** |  | [optional] 
**Forms** | [**List&lt;TaxData&gt;**](TaxData.md) | The list of data contents for all included tax forms, response should include one of &#x60;forms&#x60; or &#x60;pdf&#x60; | [optional] 
**Pdf** | **string** | PDF version of the tax statement containing all form pages, binary encoded as Base64, response should include one of &#x60;pdf&#x60; or &#x60;forms&#x60; | [optional] 
**Attributes** | [**List&lt;FiAttribute&gt;**](FiAttribute.md) | Additional tax statement attributes that the provider wishes to include | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

