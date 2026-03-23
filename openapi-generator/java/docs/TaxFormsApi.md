# TaxFormsApi

All URIs are relative to *https://api.fi.com/fdx/v6*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getTaxForm**](TaxFormsApi.md#getTaxForm) | **GET** /tax-forms/{taxFormId} | Retrieve tax form |
| [**searchForTaxForms**](TaxFormsApi.md#searchForTaxForms) | **GET** /tax-forms | Search tax forms |



## getTaxForm

> File getTaxForm(taxFormId, authorization, xFapiInteractionId, accept, fdXAPIActorType, fdXAPIDataProviderId, fdXAPIDataRecipientId, taxDataType)

Retrieve tax form

Get the form image or TaxStatement as json for a single tax document for the customer. Use [HTTP Accept request-header](https://www.w3.org/Protocols/rfc2616/rfc2616-sec14.html) to specify desired content types. See `AcceptHeader` definition for typical values

### Example

```java
import java.util.UUID;
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.model.*;
import org.openapitools.client.api.TaxFormsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.fi.com/fdx/v6");
        
        // Configure HTTP basic authorization: TaxBasicAuth
        HttpBasicAuth TaxBasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("TaxBasicAuth");
        TaxBasicAuth.setUsername("YOUR USERNAME");
        TaxBasicAuth.setPassword("YOUR PASSWORD");

        // Configure OAuth2 access token for authorization: OAuthFapi1Advanced
        OAuth OAuthFapi1Advanced = (OAuth) defaultClient.getAuthentication("OAuthFapi1Advanced");
        OAuthFapi1Advanced.setAccessToken("YOUR ACCESS TOKEN");

        TaxFormsApi apiInstance = new TaxFormsApi(defaultClient);
        String taxFormId = "taxFormId_example"; // String | The unique ID for this tax form or tax statement
        String authorization = "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkZEWCBUYXggVEYgUnVsZXMiLCJpYXQiOjE1MTYyMzkwMjJ9.SZGaxSt9EXqK1GbYTckZbygBDiqS1KaZybzzqf2VxOw"; // String | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources
        UUID xFapiInteractionId = UUID.fromString("c770aef3-6784-41f7-8e0e-ff5f97bddb3a"); // UUID | Unique identifier for this interaction
        String accept = "Accept: application/json"; // String | Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use `application/json` to request data, `application/pdf`, `application/zip` or `image/_*` MIME-types to request images. In comma-separated array format using values typically from './fdxapi.components.yaml#/components/schemas/ContentTypes' enumeration. Use in combination with TaxDataTypeQuery parameter to request `application/json` responses in 'JSON' or 'BASE64_PDF' format for tax form data
        ActorType fdXAPIActorType = ActorType.fromValue("BATCH"); // ActorType | Identifies whether the customer is present (USER) or it is a BATCH operation
        String fdXAPIDataProviderId = "fdXAPIDataProviderId_example"; // String | ID for the financial institution responding to the request
        String fdXAPIDataRecipientId = "fdXAPIDataRecipientId_example"; // String | ID for the data recipient making the request
        TaxDataType taxDataType = TaxDataType.fromValue("BASE64_PDF"); // TaxDataType | Use taxDataType to request `application/json` tax form data response in 'JSON' or 'BASE64_PDF' format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting `application/json` response
        try {
            File result = apiInstance.getTaxForm(taxFormId, authorization, xFapiInteractionId, accept, fdXAPIActorType, fdXAPIDataProviderId, fdXAPIDataRecipientId, taxDataType);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling TaxFormsApi#getTaxForm");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **taxFormId** | **String**| The unique ID for this tax form or tax statement | |
| **authorization** | **String**| The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources | |
| **xFapiInteractionId** | **UUID**| Unique identifier for this interaction | |
| **accept** | **String**| Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use &#x60;application/json&#x60; to request data, &#x60;application/pdf&#x60;, &#x60;application/zip&#x60; or &#x60;image/_*&#x60; MIME-types to request images. In comma-separated array format using values typically from &#39;./fdxapi.components.yaml#/components/schemas/ContentTypes&#39; enumeration. Use in combination with TaxDataTypeQuery parameter to request &#x60;application/json&#x60; responses in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format for tax form data | |
| **fdXAPIActorType** | **ActorType**| Identifies whether the customer is present (USER) or it is a BATCH operation | [optional] [enum: BATCH, USER] |
| **fdXAPIDataProviderId** | **String**| ID for the financial institution responding to the request | [optional] |
| **fdXAPIDataRecipientId** | **String**| ID for the data recipient making the request | [optional] |
| **taxDataType** | **TaxDataType**| Use taxDataType to request &#x60;application/json&#x60; tax form data response in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting &#x60;application/json&#x60; response | [optional] [enum: BASE64_PDF, JSON] |

### Return type

[**File**](File.md)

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


## searchForTaxForms

> File searchForTaxForms(authorization, xFapiInteractionId, accept, fdXAPIActorType, fdXAPIDataProviderId, fdXAPIDataRecipientId, accountId, taxYear, taxForms, taxDataType, resultType)

Search tax forms

Get the full lists of tax document data and tax form images available for a specific year for the current authorized customer

### Example

```java
import java.util.UUID;
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.model.*;
import org.openapitools.client.api.TaxFormsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.fi.com/fdx/v6");
        
        // Configure HTTP basic authorization: TaxBasicAuth
        HttpBasicAuth TaxBasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("TaxBasicAuth");
        TaxBasicAuth.setUsername("YOUR USERNAME");
        TaxBasicAuth.setPassword("YOUR PASSWORD");

        // Configure OAuth2 access token for authorization: OAuthFapi1Advanced
        OAuth OAuthFapi1Advanced = (OAuth) defaultClient.getAuthentication("OAuthFapi1Advanced");
        OAuthFapi1Advanced.setAccessToken("YOUR ACCESS TOKEN");

        TaxFormsApi apiInstance = new TaxFormsApi(defaultClient);
        String authorization = "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkZEWCBUYXggVEYgUnVsZXMiLCJpYXQiOjE1MTYyMzkwMjJ9.SZGaxSt9EXqK1GbYTckZbygBDiqS1KaZybzzqf2VxOw"; // String | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources
        UUID xFapiInteractionId = UUID.fromString("c770aef3-6784-41f7-8e0e-ff5f97bddb3a"); // UUID | Unique identifier for this interaction
        String accept = "Accept: application/json"; // String | Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use `application/json` to request data, `application/pdf`, `application/zip` or `image/_*` MIME-types to request images. In comma-separated array format using values typically from './fdxapi.components.yaml#/components/schemas/ContentTypes' enumeration. Use in combination with TaxDataTypeQuery parameter to request `application/json` responses in 'JSON' or 'BASE64_PDF' format for tax form data
        ActorType fdXAPIActorType = ActorType.fromValue("BATCH"); // ActorType | Identifies whether the customer is present (USER) or it is a BATCH operation
        String fdXAPIDataProviderId = "fdXAPIDataProviderId_example"; // String | ID for the financial institution responding to the request
        String fdXAPIDataRecipientId = "fdXAPIDataRecipientId_example"; // String | ID for the data recipient making the request
        String accountId = "accountId_example"; // String | Account Identifier for use in searching or authorization. Optional
        Integer taxYear = 56; // Integer | Tax year in which to search for tax forms. Optional
        List<TaxFormType> taxForms = Arrays.asList(); // List<TaxFormType> | One or more tax form type enums for the specific documents being requested. Comma separated
        TaxDataType taxDataType = TaxDataType.fromValue("BASE64_PDF"); // TaxDataType | Use taxDataType to request `application/json` tax form data response in 'JSON' or 'BASE64_PDF' format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting `application/json` response
        ResultType resultType = ResultType.fromValue("details"); // ResultType | Flag to indicate if you want a lightweight array of metadata (AccountDescriptor or Tax or Operations) or full item details (Account or a Tax subclass or Availability details). If set to 'lightweight', should only return the fields associated with the metadata entity. This field is not required, defaults to lightweight
        try {
            File result = apiInstance.searchForTaxForms(authorization, xFapiInteractionId, accept, fdXAPIActorType, fdXAPIDataProviderId, fdXAPIDataRecipientId, accountId, taxYear, taxForms, taxDataType, resultType);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling TaxFormsApi#searchForTaxForms");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **authorization** | **String**| The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources | |
| **xFapiInteractionId** | **UUID**| Unique identifier for this interaction | |
| **accept** | **String**| Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use &#x60;application/json&#x60; to request data, &#x60;application/pdf&#x60;, &#x60;application/zip&#x60; or &#x60;image/_*&#x60; MIME-types to request images. In comma-separated array format using values typically from &#39;./fdxapi.components.yaml#/components/schemas/ContentTypes&#39; enumeration. Use in combination with TaxDataTypeQuery parameter to request &#x60;application/json&#x60; responses in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format for tax form data | |
| **fdXAPIActorType** | **ActorType**| Identifies whether the customer is present (USER) or it is a BATCH operation | [optional] [enum: BATCH, USER] |
| **fdXAPIDataProviderId** | **String**| ID for the financial institution responding to the request | [optional] |
| **fdXAPIDataRecipientId** | **String**| ID for the data recipient making the request | [optional] |
| **accountId** | **String**| Account Identifier for use in searching or authorization. Optional | [optional] |
| **taxYear** | **Integer**| Tax year in which to search for tax forms. Optional | [optional] |
| **taxForms** | **List&lt;TaxFormType&gt;**| One or more tax form type enums for the specific documents being requested. Comma separated | [optional] |
| **taxDataType** | **TaxDataType**| Use taxDataType to request &#x60;application/json&#x60; tax form data response in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting &#x60;application/json&#x60; response | [optional] [enum: BASE64_PDF, JSON] |
| **resultType** | **ResultType**| Flag to indicate if you want a lightweight array of metadata (AccountDescriptor or Tax or Operations) or full item details (Account or a Tax subclass or Availability details). If set to &#39;lightweight&#39;, should only return the fields associated with the metadata entity. This field is not required, defaults to lightweight | [optional] [default to lightweight] [enum: details, lightweight] |

### Return type

[**File**](File.md)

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

