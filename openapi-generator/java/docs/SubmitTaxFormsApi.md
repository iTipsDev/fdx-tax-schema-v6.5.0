# SubmitTaxFormsApi

All URIs are relative to *https://api.fi.com/fdx/v6*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createTaxForm**](SubmitTaxFormsApi.md#createTaxForm) | **POST** /tax-forms | Create tax form |
| [**updateTaxForm**](SubmitTaxFormsApi.md#updateTaxForm) | **PUT** /tax-forms/{taxFormId} | Update tax form |



## createTaxForm

> TaxStatement createTaxForm(authorization, xFapiInteractionId, fdXAPIActorType, fdXAPIDataProviderId, fdXAPIDataRecipientId, taxStatement)

Create tax form

Submit the data for a specific tax document

### Example

```java
import java.util.UUID;
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.model.*;
import org.openapitools.client.api.SubmitTaxFormsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.fi.com/fdx/v6");
        
        // Configure OAuth2 access token for authorization: OAuthFapi1Baseline
        OAuth OAuthFapi1Baseline = (OAuth) defaultClient.getAuthentication("OAuthFapi1Baseline");
        OAuthFapi1Baseline.setAccessToken("YOUR ACCESS TOKEN");

        SubmitTaxFormsApi apiInstance = new SubmitTaxFormsApi(defaultClient);
        String authorization = "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkZEWCBUYXggVEYgUnVsZXMiLCJpYXQiOjE1MTYyMzkwMjJ9.SZGaxSt9EXqK1GbYTckZbygBDiqS1KaZybzzqf2VxOw"; // String | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources
        UUID xFapiInteractionId = UUID.fromString("c770aef3-6784-41f7-8e0e-ff5f97bddb3a"); // UUID | Unique identifier for this interaction
        ActorType fdXAPIActorType = ActorType.fromValue("BATCH"); // ActorType | Identifies whether the customer is present (USER) or it is a BATCH operation
        String fdXAPIDataProviderId = "fdXAPIDataProviderId_example"; // String | ID for the financial institution responding to the request
        String fdXAPIDataRecipientId = "fdXAPIDataRecipientId_example"; // String | ID for the data recipient making the request
        TaxStatement taxStatement = new TaxStatement(); // TaxStatement | 
        try {
            TaxStatement result = apiInstance.createTaxForm(authorization, xFapiInteractionId, fdXAPIActorType, fdXAPIDataProviderId, fdXAPIDataRecipientId, taxStatement);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SubmitTaxFormsApi#createTaxForm");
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
| **fdXAPIActorType** | **ActorType**| Identifies whether the customer is present (USER) or it is a BATCH operation | [optional] [enum: BATCH, USER] |
| **fdXAPIDataProviderId** | **String**| ID for the financial institution responding to the request | [optional] |
| **fdXAPIDataRecipientId** | **String**| ID for the data recipient making the request | [optional] |
| **taxStatement** | [**TaxStatement**](TaxStatement.md)|  | [optional] |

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


## updateTaxForm

> updateTaxForm(taxFormId, authorization, xFapiInteractionId, fdXAPIActorType, fdXAPIDataProviderId, fdXAPIDataRecipientId, taxStatement)

Update tax form

Update tax document. Allows you to upload and replace binaries or json document

### Example

```java
import java.util.UUID;
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.model.*;
import org.openapitools.client.api.SubmitTaxFormsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.fi.com/fdx/v6");
        
        // Configure OAuth2 access token for authorization: OAuthFapi1Baseline
        OAuth OAuthFapi1Baseline = (OAuth) defaultClient.getAuthentication("OAuthFapi1Baseline");
        OAuthFapi1Baseline.setAccessToken("YOUR ACCESS TOKEN");

        SubmitTaxFormsApi apiInstance = new SubmitTaxFormsApi(defaultClient);
        String taxFormId = "taxFormId_example"; // String | The unique ID for this tax form or tax statement
        String authorization = "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkZEWCBUYXggVEYgUnVsZXMiLCJpYXQiOjE1MTYyMzkwMjJ9.SZGaxSt9EXqK1GbYTckZbygBDiqS1KaZybzzqf2VxOw"; // String | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources
        UUID xFapiInteractionId = UUID.fromString("c770aef3-6784-41f7-8e0e-ff5f97bddb3a"); // UUID | Unique identifier for this interaction
        ActorType fdXAPIActorType = ActorType.fromValue("BATCH"); // ActorType | Identifies whether the customer is present (USER) or it is a BATCH operation
        String fdXAPIDataProviderId = "fdXAPIDataProviderId_example"; // String | ID for the financial institution responding to the request
        String fdXAPIDataRecipientId = "fdXAPIDataRecipientId_example"; // String | ID for the data recipient making the request
        TaxStatement taxStatement = new TaxStatement(); // TaxStatement | 
        try {
            apiInstance.updateTaxForm(taxFormId, authorization, xFapiInteractionId, fdXAPIActorType, fdXAPIDataProviderId, fdXAPIDataRecipientId, taxStatement);
        } catch (ApiException e) {
            System.err.println("Exception when calling SubmitTaxFormsApi#updateTaxForm");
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
| **fdXAPIActorType** | **ActorType**| Identifies whether the customer is present (USER) or it is a BATCH operation | [optional] [enum: BATCH, USER] |
| **fdXAPIDataProviderId** | **String**| ID for the financial institution responding to the request | [optional] |
| **fdXAPIDataRecipientId** | **String**| ID for the data recipient making the request | [optional] |
| **taxStatement** | [**TaxStatement**](TaxStatement.md)|  | [optional] |

### Return type

null (empty response body)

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

