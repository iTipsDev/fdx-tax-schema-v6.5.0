# Org.OpenAPITools.Api.SubmitTaxFormsApi

All URIs are relative to *https://api.fi.com/fdx/v6*

| Method | HTTP request | Description |
|--------|--------------|-------------|
| [**CreateTaxForm**](SubmitTaxFormsApi.md#createtaxform) | **POST** /tax-forms | Create tax form |
| [**UpdateTaxForm**](SubmitTaxFormsApi.md#updatetaxform) | **PUT** /tax-forms/{taxFormId} | Update tax form |

<a id="createtaxform"></a>
# **CreateTaxForm**
> TaxStatement CreateTaxForm (string authorization, Guid xFapiInteractionId, ActorType fDXAPIActorType = null, string fDXAPIDataProviderId = null, string fDXAPIDataRecipientId = null, TaxStatement taxStatement = null)

Create tax form

Submit the data for a specific tax document


### Parameters

| Name | Type | Description | Notes |
|------|------|-------------|-------|
| **authorization** | **string** | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources |  |
| **xFapiInteractionId** | **Guid** | Unique identifier for this interaction |  |
| **fDXAPIActorType** | **ActorType** | Identifies whether the customer is present (USER) or it is a BATCH operation | [optional]  |
| **fDXAPIDataProviderId** | **string** | ID for the financial institution responding to the request | [optional]  |
| **fDXAPIDataRecipientId** | **string** | ID for the data recipient making the request | [optional]  |
| **taxStatement** | [**TaxStatement**](TaxStatement.md) |  | [optional]  |

### Return type

[**TaxStatement**](TaxStatement.md)

### Authorization

[OAuthFapi1Baseline](../README.md#OAuthFapi1Baseline)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Created document for the tax data submitted |  * x-fapi-interaction-id -  <br>  |
| **206** | Partial Content success creating customer tax document, some errors are being returned |  * x-fapi-interaction-id -  <br>  |
| **400** | Tax Form type is not supported |  * x-fapi-interaction-id -  <br>  |
| **500** | Catch-all exception where request was not processed due to an internal outage/issue. Consider other more specific errors before using this error |  * x-fapi-interaction-id -  <br>  |
| **501** | Error when FdxVersion in Header is not one of those implemented at backend |  * x-fapi-interaction-id -  <br>  |
| **503** | System is down for maintenance |  * x-fapi-interaction-id -  <br>  |

[[Back to top]](#) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to Model list]](../../README.md#documentation-for-models) [[Back to README]](../../README.md)

<a id="updatetaxform"></a>
# **UpdateTaxForm**
> void UpdateTaxForm (string taxFormId, string authorization, Guid xFapiInteractionId, ActorType fDXAPIActorType = null, string fDXAPIDataProviderId = null, string fDXAPIDataRecipientId = null, TaxStatement taxStatement = null)

Update tax form

Update tax document. Allows you to upload and replace binaries or json document


### Parameters

| Name | Type | Description | Notes |
|------|------|-------------|-------|
| **taxFormId** | **string** | The unique ID for this tax form or tax statement |  |
| **authorization** | **string** | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources |  |
| **xFapiInteractionId** | **Guid** | Unique identifier for this interaction |  |
| **fDXAPIActorType** | **ActorType** | Identifies whether the customer is present (USER) or it is a BATCH operation | [optional]  |
| **fDXAPIDataProviderId** | **string** | ID for the financial institution responding to the request | [optional]  |
| **fDXAPIDataRecipientId** | **string** | ID for the data recipient making the request | [optional]  |
| **taxStatement** | [**TaxStatement**](TaxStatement.md) |  | [optional]  |

### Return type

void (empty response body)

### Authorization

[OAuthFapi1Baseline](../README.md#OAuthFapi1Baseline)

### HTTP request headers

 - **Content-Type**: application/json, application/pdf, image/gif, image/jpeg, image/tiff, image/png
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Ok |  * x-fapi-interaction-id -  <br>  |
| **206** | Partial Content success updating customer tax document, some errors are being returned |  * x-fapi-interaction-id -  <br>  |
| **415** | Server does not support the content type uploaded |  * x-fapi-interaction-id -  <br>  |

[[Back to top]](#) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to Model list]](../../README.md#documentation-for-models) [[Back to README]](../../README.md)

