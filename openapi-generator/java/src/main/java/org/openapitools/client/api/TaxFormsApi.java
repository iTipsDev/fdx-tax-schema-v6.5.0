package org.openapitools.client.api;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiResponse;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import javax.ws.rs.core.GenericType;

import org.openapitools.client.model.ActorType;
import org.openapitools.client.model.Error;
import java.io.File;
import org.openapitools.client.model.ResultType;
import org.openapitools.client.model.TaxDataType;
import org.openapitools.client.model.TaxFormType;
import org.openapitools.client.model.TaxStatement;
import org.openapitools.client.model.TaxStatementList;
import java.util.UUID;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.20.0")
public class TaxFormsApi {
  private ApiClient apiClient;

  public TaxFormsApi() {
    this(Configuration.getDefaultApiClient());
  }

  public TaxFormsApi(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  /**
   * Get the API client
   *
   * @return API client
   */
  public ApiClient getApiClient() {
    return apiClient;
  }

  /**
   * Set the API client
   *
   * @param apiClient an instance of API client
   */
  public void setApiClient(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  /**
   * Retrieve tax form
   * Get the form image or TaxStatement as json for a single tax document for the customer. Use [HTTP Accept request-header](https://www.w3.org/Protocols/rfc2616/rfc2616-sec14.html) to specify desired content types. See &#x60;AcceptHeader&#x60; definition for typical values
   * @param taxFormId The unique ID for this tax form or tax statement (required)
   * @param authorization The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources (required)
   * @param xFapiInteractionId Unique identifier for this interaction (required)
   * @param accept Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use &#x60;application/json&#x60; to request data, &#x60;application/pdf&#x60;, &#x60;application/zip&#x60; or &#x60;image/_*&#x60; MIME-types to request images. In comma-separated array format using values typically from &#39;./fdxapi.components.yaml#/components/schemas/ContentTypes&#39; enumeration. Use in combination with TaxDataTypeQuery parameter to request &#x60;application/json&#x60; responses in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format for tax form data (required)
   * @param fdXAPIActorType Identifies whether the customer is present (USER) or it is a BATCH operation (optional)
   * @param fdXAPIDataProviderId ID for the financial institution responding to the request (optional)
   * @param fdXAPIDataRecipientId ID for the data recipient making the request (optional)
   * @param taxDataType Use taxDataType to request &#x60;application/json&#x60; tax form data response in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting &#x60;application/json&#x60; response (optional)
   * @return File
   * @throws ApiException if fails to make API call
   * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
       <tr><td> 200 </td><td> The document image or TaxStatement as json for a single tax document for the customer. A single document can include multiple IRS tax forms and/or other reporting statements as delivered by providers </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 206 </td><td> Partial Content success retrieving a customer tax document, some errors are being returned </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 400 </td><td> Account ID is required for searching or validating authorization </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 404 </td><td> Tax Form for provided Tax Form ID was not found </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 406 </td><td> Content Type not Supported </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 409 </td><td> Tax forms are not currently available for this account or this year </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 500 </td><td> Catch-all exception where request was not processed due to an internal outage/issue. Consider other more specific errors before using this error </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 501 </td><td> Error when FdxVersion in Header is not one of those implemented at backend </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 503 </td><td> System is down for maintenance </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
     </table>
   */
  public File getTaxForm(@javax.annotation.Nonnull String taxFormId, @javax.annotation.Nonnull String authorization, @javax.annotation.Nonnull UUID xFapiInteractionId, @javax.annotation.Nonnull String accept, @javax.annotation.Nullable ActorType fdXAPIActorType, @javax.annotation.Nullable String fdXAPIDataProviderId, @javax.annotation.Nullable String fdXAPIDataRecipientId, @javax.annotation.Nullable TaxDataType taxDataType) throws ApiException {
    return getTaxFormWithHttpInfo(taxFormId, authorization, xFapiInteractionId, accept, fdXAPIActorType, fdXAPIDataProviderId, fdXAPIDataRecipientId, taxDataType).getData();
  }

  /**
   * Retrieve tax form
   * Get the form image or TaxStatement as json for a single tax document for the customer. Use [HTTP Accept request-header](https://www.w3.org/Protocols/rfc2616/rfc2616-sec14.html) to specify desired content types. See &#x60;AcceptHeader&#x60; definition for typical values
   * @param taxFormId The unique ID for this tax form or tax statement (required)
   * @param authorization The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources (required)
   * @param xFapiInteractionId Unique identifier for this interaction (required)
   * @param accept Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use &#x60;application/json&#x60; to request data, &#x60;application/pdf&#x60;, &#x60;application/zip&#x60; or &#x60;image/_*&#x60; MIME-types to request images. In comma-separated array format using values typically from &#39;./fdxapi.components.yaml#/components/schemas/ContentTypes&#39; enumeration. Use in combination with TaxDataTypeQuery parameter to request &#x60;application/json&#x60; responses in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format for tax form data (required)
   * @param fdXAPIActorType Identifies whether the customer is present (USER) or it is a BATCH operation (optional)
   * @param fdXAPIDataProviderId ID for the financial institution responding to the request (optional)
   * @param fdXAPIDataRecipientId ID for the data recipient making the request (optional)
   * @param taxDataType Use taxDataType to request &#x60;application/json&#x60; tax form data response in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting &#x60;application/json&#x60; response (optional)
   * @return ApiResponse&lt;File&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
       <tr><td> 200 </td><td> The document image or TaxStatement as json for a single tax document for the customer. A single document can include multiple IRS tax forms and/or other reporting statements as delivered by providers </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 206 </td><td> Partial Content success retrieving a customer tax document, some errors are being returned </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 400 </td><td> Account ID is required for searching or validating authorization </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 404 </td><td> Tax Form for provided Tax Form ID was not found </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 406 </td><td> Content Type not Supported </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 409 </td><td> Tax forms are not currently available for this account or this year </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 500 </td><td> Catch-all exception where request was not processed due to an internal outage/issue. Consider other more specific errors before using this error </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 501 </td><td> Error when FdxVersion in Header is not one of those implemented at backend </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 503 </td><td> System is down for maintenance </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
     </table>
   */
  public ApiResponse<File> getTaxFormWithHttpInfo(@javax.annotation.Nonnull String taxFormId, @javax.annotation.Nonnull String authorization, @javax.annotation.Nonnull UUID xFapiInteractionId, @javax.annotation.Nonnull String accept, @javax.annotation.Nullable ActorType fdXAPIActorType, @javax.annotation.Nullable String fdXAPIDataProviderId, @javax.annotation.Nullable String fdXAPIDataRecipientId, @javax.annotation.Nullable TaxDataType taxDataType) throws ApiException {
    // Check required parameters
    if (taxFormId == null) {
      throw new ApiException(400, "Missing the required parameter 'taxFormId' when calling getTaxForm");
    }
    if (authorization == null) {
      throw new ApiException(400, "Missing the required parameter 'authorization' when calling getTaxForm");
    }
    if (xFapiInteractionId == null) {
      throw new ApiException(400, "Missing the required parameter 'xFapiInteractionId' when calling getTaxForm");
    }
    if (accept == null) {
      throw new ApiException(400, "Missing the required parameter 'accept' when calling getTaxForm");
    }

    // Path parameters
    String localVarPath = "/tax-forms/{taxFormId}"
            .replaceAll("\\{taxFormId}", apiClient.escapeString(taxFormId.toString()));

    // Query parameters
    List<Pair> localVarQueryParams = new ArrayList<>(
            apiClient.parameterToPairs("", "taxDataType", taxDataType)
    );

    // Header parameters
    Map<String, String> localVarHeaderParams = new LinkedHashMap<>();
    localVarHeaderParams.put("Authorization", apiClient.parameterToString(authorization));
    localVarHeaderParams.put("x-fapi-interaction-id", apiClient.parameterToString(xFapiInteractionId));
    if (fdXAPIActorType != null) {
      localVarHeaderParams.put("FDX-API-Actor-Type", apiClient.parameterToString(fdXAPIActorType));
    }
    if (fdXAPIDataProviderId != null) {
      localVarHeaderParams.put("FDX-API-Data-Provider-Id", apiClient.parameterToString(fdXAPIDataProviderId));
    }
    if (fdXAPIDataRecipientId != null) {
      localVarHeaderParams.put("FDX-API-Data-Recipient-Id", apiClient.parameterToString(fdXAPIDataRecipientId));
    }
    localVarHeaderParams.put("Accept", apiClient.parameterToString(accept));

    String localVarAccept = apiClient.selectHeaderAccept("application/pdf", "application/zip", "image/gif", "image/jpeg", "image/tiff", "image/png", "application/json");
    String localVarContentType = apiClient.selectHeaderContentType();
    String[] localVarAuthNames = new String[] {"TaxBasicAuth", "OAuthFapi1Advanced"};
    GenericType<File> localVarReturnType = new GenericType<File>() {};
    return apiClient.invokeAPI("TaxFormsApi.getTaxForm", localVarPath, "GET", localVarQueryParams, null,
                               localVarHeaderParams, new LinkedHashMap<>(), new LinkedHashMap<>(), localVarAccept, localVarContentType,
                               localVarAuthNames, localVarReturnType, false);
  }
  /**
   * Search tax forms
   * Get the full lists of tax document data and tax form images available for a specific year for the current authorized customer
   * @param authorization The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources (required)
   * @param xFapiInteractionId Unique identifier for this interaction (required)
   * @param accept Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use &#x60;application/json&#x60; to request data, &#x60;application/pdf&#x60;, &#x60;application/zip&#x60; or &#x60;image/_*&#x60; MIME-types to request images. In comma-separated array format using values typically from &#39;./fdxapi.components.yaml#/components/schemas/ContentTypes&#39; enumeration. Use in combination with TaxDataTypeQuery parameter to request &#x60;application/json&#x60; responses in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format for tax form data (required)
   * @param fdXAPIActorType Identifies whether the customer is present (USER) or it is a BATCH operation (optional)
   * @param fdXAPIDataProviderId ID for the financial institution responding to the request (optional)
   * @param fdXAPIDataRecipientId ID for the data recipient making the request (optional)
   * @param accountId Account Identifier for use in searching or authorization. Optional (optional)
   * @param taxYear Tax year in which to search for tax forms. Optional (optional)
   * @param taxForms One or more tax form type enums for the specific documents being requested. Comma separated (optional)
   * @param taxDataType Use taxDataType to request &#x60;application/json&#x60; tax form data response in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting &#x60;application/json&#x60; response (optional)
   * @param resultType Flag to indicate if you want a lightweight array of metadata (AccountDescriptor or Tax or Operations) or full item details (Account or a Tax subclass or Availability details). If set to &#39;lightweight&#39;, should only return the fields associated with the metadata entity. This field is not required, defaults to lightweight (optional, default to lightweight)
   * @return File
   * @throws ApiException if fails to make API call
   * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
       <tr><td> 200 </td><td> Array of all the tax document data and tax form images available for the customer matching search criteria </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 206 </td><td> Partial Content success searching for customer Tax Data forms, some errors are being returned </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 400 </td><td> Request is invalid or parameter values are not supported </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 404 </td><td> Tax Form not Found </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 406 </td><td> Content Type not Supported </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 409 </td><td> Tax forms are not currently available for this account or this year </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 500 </td><td> Catch-all exception where request was not processed due to an internal outage/issue. Consider other more specific errors before using this error </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 501 </td><td> Error when FdxVersion in Header is not one of those implemented at backend </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 503 </td><td> System is down for maintenance </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
     </table>
   */
  public File searchForTaxForms(@javax.annotation.Nonnull String authorization, @javax.annotation.Nonnull UUID xFapiInteractionId, @javax.annotation.Nonnull String accept, @javax.annotation.Nullable ActorType fdXAPIActorType, @javax.annotation.Nullable String fdXAPIDataProviderId, @javax.annotation.Nullable String fdXAPIDataRecipientId, @javax.annotation.Nullable String accountId, @javax.annotation.Nullable Integer taxYear, @javax.annotation.Nullable List<TaxFormType> taxForms, @javax.annotation.Nullable TaxDataType taxDataType, @javax.annotation.Nullable ResultType resultType) throws ApiException {
    return searchForTaxFormsWithHttpInfo(authorization, xFapiInteractionId, accept, fdXAPIActorType, fdXAPIDataProviderId, fdXAPIDataRecipientId, accountId, taxYear, taxForms, taxDataType, resultType).getData();
  }

  /**
   * Search tax forms
   * Get the full lists of tax document data and tax form images available for a specific year for the current authorized customer
   * @param authorization The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources (required)
   * @param xFapiInteractionId Unique identifier for this interaction (required)
   * @param accept Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use &#x60;application/json&#x60; to request data, &#x60;application/pdf&#x60;, &#x60;application/zip&#x60; or &#x60;image/_*&#x60; MIME-types to request images. In comma-separated array format using values typically from &#39;./fdxapi.components.yaml#/components/schemas/ContentTypes&#39; enumeration. Use in combination with TaxDataTypeQuery parameter to request &#x60;application/json&#x60; responses in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format for tax form data (required)
   * @param fdXAPIActorType Identifies whether the customer is present (USER) or it is a BATCH operation (optional)
   * @param fdXAPIDataProviderId ID for the financial institution responding to the request (optional)
   * @param fdXAPIDataRecipientId ID for the data recipient making the request (optional)
   * @param accountId Account Identifier for use in searching or authorization. Optional (optional)
   * @param taxYear Tax year in which to search for tax forms. Optional (optional)
   * @param taxForms One or more tax form type enums for the specific documents being requested. Comma separated (optional)
   * @param taxDataType Use taxDataType to request &#x60;application/json&#x60; tax form data response in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting &#x60;application/json&#x60; response (optional)
   * @param resultType Flag to indicate if you want a lightweight array of metadata (AccountDescriptor or Tax or Operations) or full item details (Account or a Tax subclass or Availability details). If set to &#39;lightweight&#39;, should only return the fields associated with the metadata entity. This field is not required, defaults to lightweight (optional, default to lightweight)
   * @return ApiResponse&lt;File&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
       <tr><td> 200 </td><td> Array of all the tax document data and tax form images available for the customer matching search criteria </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 206 </td><td> Partial Content success searching for customer Tax Data forms, some errors are being returned </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 400 </td><td> Request is invalid or parameter values are not supported </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 404 </td><td> Tax Form not Found </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 406 </td><td> Content Type not Supported </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 409 </td><td> Tax forms are not currently available for this account or this year </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 500 </td><td> Catch-all exception where request was not processed due to an internal outage/issue. Consider other more specific errors before using this error </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 501 </td><td> Error when FdxVersion in Header is not one of those implemented at backend </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 503 </td><td> System is down for maintenance </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
     </table>
   */
  public ApiResponse<File> searchForTaxFormsWithHttpInfo(@javax.annotation.Nonnull String authorization, @javax.annotation.Nonnull UUID xFapiInteractionId, @javax.annotation.Nonnull String accept, @javax.annotation.Nullable ActorType fdXAPIActorType, @javax.annotation.Nullable String fdXAPIDataProviderId, @javax.annotation.Nullable String fdXAPIDataRecipientId, @javax.annotation.Nullable String accountId, @javax.annotation.Nullable Integer taxYear, @javax.annotation.Nullable List<TaxFormType> taxForms, @javax.annotation.Nullable TaxDataType taxDataType, @javax.annotation.Nullable ResultType resultType) throws ApiException {
    // Check required parameters
    if (authorization == null) {
      throw new ApiException(400, "Missing the required parameter 'authorization' when calling searchForTaxForms");
    }
    if (xFapiInteractionId == null) {
      throw new ApiException(400, "Missing the required parameter 'xFapiInteractionId' when calling searchForTaxForms");
    }
    if (accept == null) {
      throw new ApiException(400, "Missing the required parameter 'accept' when calling searchForTaxForms");
    }

    // Query parameters
    List<Pair> localVarQueryParams = new ArrayList<>(
            apiClient.parameterToPairs("", "accountId", accountId)
    );
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "taxYear", taxYear));
    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "taxForms", taxForms));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "taxDataType", taxDataType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "resultType", resultType));

    // Header parameters
    Map<String, String> localVarHeaderParams = new LinkedHashMap<>();
    localVarHeaderParams.put("Authorization", apiClient.parameterToString(authorization));
    localVarHeaderParams.put("x-fapi-interaction-id", apiClient.parameterToString(xFapiInteractionId));
    if (fdXAPIActorType != null) {
      localVarHeaderParams.put("FDX-API-Actor-Type", apiClient.parameterToString(fdXAPIActorType));
    }
    if (fdXAPIDataProviderId != null) {
      localVarHeaderParams.put("FDX-API-Data-Provider-Id", apiClient.parameterToString(fdXAPIDataProviderId));
    }
    if (fdXAPIDataRecipientId != null) {
      localVarHeaderParams.put("FDX-API-Data-Recipient-Id", apiClient.parameterToString(fdXAPIDataRecipientId));
    }
    localVarHeaderParams.put("Accept", apiClient.parameterToString(accept));

    String localVarAccept = apiClient.selectHeaderAccept("application/zip", "application/json");
    String localVarContentType = apiClient.selectHeaderContentType();
    String[] localVarAuthNames = new String[] {"TaxBasicAuth", "OAuthFapi1Advanced"};
    GenericType<File> localVarReturnType = new GenericType<File>() {};
    return apiClient.invokeAPI("TaxFormsApi.searchForTaxForms", "/tax-forms", "GET", localVarQueryParams, null,
                               localVarHeaderParams, new LinkedHashMap<>(), new LinkedHashMap<>(), localVarAccept, localVarContentType,
                               localVarAuthNames, localVarReturnType, false);
  }
}
