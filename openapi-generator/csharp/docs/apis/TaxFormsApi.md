# Org.OpenAPITools.Api.TaxFormsApi

All URIs are relative to *https://api.fi.com/fdx/v6*

| Method | HTTP request | Description |
|--------|--------------|-------------|
| [**GetTaxForm**](TaxFormsApi.md#gettaxform) | **GET** /tax-forms/{taxFormId} | Retrieve tax form |
| [**SearchForTaxForms**](TaxFormsApi.md#searchfortaxforms) | **GET** /tax-forms | Search tax forms |

<a id="gettaxform"></a>
# **GetTaxForm**
> System.IO.Stream GetTaxForm (string taxFormId, string authorization, Guid xFapiInteractionId, string accept, ActorType fDXAPIActorType = null, string fDXAPIDataProviderId = null, string fDXAPIDataRecipientId = null, TaxDataType taxDataType = null)

Retrieve tax form

Get the form image or TaxStatement as json for a single tax document for the customer. Use [HTTP Accept request-header](https://www.w3.org/Protocols/rfc2616/rfc2616-sec14.html) to specify desired content types. See `AcceptHeader` definition for typical values


### Parameters

| Name | Type | Description | Notes |
|------|------|-------------|-------|
| **taxFormId** | **string** | The unique ID for this tax form or tax statement |  |
| **authorization** | **string** | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources |  |
| **xFapiInteractionId** | **Guid** | Unique identifier for this interaction |  |
| **accept** | **string** | Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use &#x60;application/json&#x60; to request data, &#x60;application/pdf&#x60;, &#x60;application/zip&#x60; or &#x60;image/_*&#x60; MIME-types to request images. In comma-separated array format using values typically from &#39;./fdxapi.components.yaml#/components/schemas/ContentTypes&#39; enumeration. Use in combination with TaxDataTypeQuery parameter to request &#x60;application/json&#x60; responses in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format for tax form data |  |
| **fDXAPIActorType** | **ActorType** | Identifies whether the customer is present (USER) or it is a BATCH operation | [optional]  |
| **fDXAPIDataProviderId** | **string** | ID for the financial institution responding to the request | [optional]  |
| **fDXAPIDataRecipientId** | **string** | ID for the data recipient making the request | [optional]  |
| **taxDataType** | **TaxDataType** | Use taxDataType to request &#x60;application/json&#x60; tax form data response in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting &#x60;application/json&#x60; response | [optional]  |

### Return type

**System.IO.Stream**

### Authorization

[TaxBasicAuth](../README.md#TaxBasicAuth), [OAuthFapi1Advanced](../README.md#OAuthFapi1Advanced)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/pdf, application/zip, image/gif, image/jpeg, image/tiff, image/png, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The document image or TaxStatement as json for a single tax document for the customer. A single document can include multiple IRS tax forms and/or other reporting statements as delivered by providers |  * x-fapi-interaction-id -  <br>  |
| **206** | Partial Content success retrieving a customer tax document, some errors are being returned |  * x-fapi-interaction-id -  <br>  |
| **400** | Account ID is required for searching or validating authorization |  * x-fapi-interaction-id -  <br>  |
| **404** | Tax Form for provided Tax Form ID was not found |  * x-fapi-interaction-id -  <br>  |
| **406** | Content Type not Supported |  * x-fapi-interaction-id -  <br>  |
| **409** | Tax forms are not currently available for this account or this year |  * x-fapi-interaction-id -  <br>  |
| **500** | Catch-all exception where request was not processed due to an internal outage/issue. Consider other more specific errors before using this error |  * x-fapi-interaction-id -  <br>  |
| **501** | Error when FdxVersion in Header is not one of those implemented at backend |  * x-fapi-interaction-id -  <br>  |
| **503** | System is down for maintenance |  * x-fapi-interaction-id -  <br>  |

[[Back to top]](#) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to Model list]](../../README.md#documentation-for-models) [[Back to README]](../../README.md)

<a id="searchfortaxforms"></a>
# **SearchForTaxForms**
> System.IO.Stream SearchForTaxForms (string authorization, Guid xFapiInteractionId, string accept, ActorType fDXAPIActorType = null, string fDXAPIDataProviderId = null, string fDXAPIDataRecipientId = null, string accountId = null, int taxYear = null, List<TaxFormType> taxForms = null, TaxDataType taxDataType = null, ResultType resultType = null)

Search tax forms

Get the full lists of tax document data and tax form images available for a specific year for the current authorized customer


### Parameters

| Name | Type | Description | Notes |
|------|------|-------------|-------|
| **authorization** | **string** | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources |  |
| **xFapiInteractionId** | **Guid** | Unique identifier for this interaction |  |
| **accept** | **string** | Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use &#x60;application/json&#x60; to request data, &#x60;application/pdf&#x60;, &#x60;application/zip&#x60; or &#x60;image/_*&#x60; MIME-types to request images. In comma-separated array format using values typically from &#39;./fdxapi.components.yaml#/components/schemas/ContentTypes&#39; enumeration. Use in combination with TaxDataTypeQuery parameter to request &#x60;application/json&#x60; responses in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format for tax form data |  |
| **fDXAPIActorType** | **ActorType** | Identifies whether the customer is present (USER) or it is a BATCH operation | [optional]  |
| **fDXAPIDataProviderId** | **string** | ID for the financial institution responding to the request | [optional]  |
| **fDXAPIDataRecipientId** | **string** | ID for the data recipient making the request | [optional]  |
| **accountId** | **string** | Account Identifier for use in searching or authorization. Optional | [optional]  |
| **taxYear** | **int** | Tax year in which to search for tax forms. Optional | [optional]  |
| **taxForms** | [**List&lt;TaxFormType&gt;**](TaxFormType.md) | One or more tax form type enums for the specific documents being requested. Comma separated | [optional]  |
| **taxDataType** | **TaxDataType** | Use taxDataType to request &#x60;application/json&#x60; tax form data response in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting &#x60;application/json&#x60; response | [optional]  |
| **resultType** | **ResultType** | Flag to indicate if you want a lightweight array of metadata (AccountDescriptor or Tax or Operations) or full item details (Account or a Tax subclass or Availability details). If set to &#39;lightweight&#39;, should only return the fields associated with the metadata entity. This field is not required, defaults to lightweight | [optional]  |

### Return type

**System.IO.Stream**

### Authorization

[TaxBasicAuth](../README.md#TaxBasicAuth), [OAuthFapi1Advanced](../README.md#OAuthFapi1Advanced)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/zip, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Array of all the tax document data and tax form images available for the customer matching search criteria |  * x-fapi-interaction-id -  <br>  |
| **206** | Partial Content success searching for customer Tax Data forms, some errors are being returned |  * x-fapi-interaction-id -  <br>  |
| **400** | Request is invalid or parameter values are not supported |  * x-fapi-interaction-id -  <br>  |
| **404** | Tax Form not Found |  * x-fapi-interaction-id -  <br>  |
| **406** | Content Type not Supported |  * x-fapi-interaction-id -  <br>  |
| **409** | Tax forms are not currently available for this account or this year |  * x-fapi-interaction-id -  <br>  |
| **500** | Catch-all exception where request was not processed due to an internal outage/issue. Consider other more specific errors before using this error |  * x-fapi-interaction-id -  <br>  |
| **501** | Error when FdxVersion in Header is not one of those implemented at backend |  * x-fapi-interaction-id -  <br>  |
| **503** | System is down for maintenance |  * x-fapi-interaction-id -  <br>  |

[[Back to top]](#) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to Model list]](../../README.md#documentation-for-models) [[Back to README]](../../README.md)

