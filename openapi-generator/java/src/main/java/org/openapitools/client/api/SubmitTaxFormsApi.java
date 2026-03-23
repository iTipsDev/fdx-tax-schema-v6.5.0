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
import org.openapitools.client.model.TaxStatement;
import java.util.UUID;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.20.0")
public class SubmitTaxFormsApi {
  private ApiClient apiClient;

  public SubmitTaxFormsApi() {
    this(Configuration.getDefaultApiClient());
  }

  public SubmitTaxFormsApi(ApiClient apiClient) {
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
   * Create tax form
   * Submit the data for a specific tax document
   * @param authorization The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources (required)
   * @param xFapiInteractionId Unique identifier for this interaction (required)
   * @param fdXAPIActorType Identifies whether the customer is present (USER) or it is a BATCH operation (optional)
   * @param fdXAPIDataProviderId ID for the financial institution responding to the request (optional)
   * @param fdXAPIDataRecipientId ID for the data recipient making the request (optional)
   * @param taxStatement  (optional)
   * @return TaxStatement
   * @throws ApiException if fails to make API call
   * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
       <tr><td> 201 </td><td> Created document for the tax data submitted </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 206 </td><td> Partial Content success creating customer tax document, some errors are being returned </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 400 </td><td> Tax Form type is not supported </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 500 </td><td> Catch-all exception where request was not processed due to an internal outage/issue. Consider other more specific errors before using this error </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 501 </td><td> Error when FdxVersion in Header is not one of those implemented at backend </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 503 </td><td> System is down for maintenance </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
     </table>
   */
  public TaxStatement createTaxForm(@javax.annotation.Nonnull String authorization, @javax.annotation.Nonnull UUID xFapiInteractionId, @javax.annotation.Nullable ActorType fdXAPIActorType, @javax.annotation.Nullable String fdXAPIDataProviderId, @javax.annotation.Nullable String fdXAPIDataRecipientId, @javax.annotation.Nullable TaxStatement taxStatement) throws ApiException {
    return createTaxFormWithHttpInfo(authorization, xFapiInteractionId, fdXAPIActorType, fdXAPIDataProviderId, fdXAPIDataRecipientId, taxStatement).getData();
  }

  /**
   * Create tax form
   * Submit the data for a specific tax document
   * @param authorization The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources (required)
   * @param xFapiInteractionId Unique identifier for this interaction (required)
   * @param fdXAPIActorType Identifies whether the customer is present (USER) or it is a BATCH operation (optional)
   * @param fdXAPIDataProviderId ID for the financial institution responding to the request (optional)
   * @param fdXAPIDataRecipientId ID for the data recipient making the request (optional)
   * @param taxStatement  (optional)
   * @return ApiResponse&lt;TaxStatement&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
       <tr><td> 201 </td><td> Created document for the tax data submitted </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 206 </td><td> Partial Content success creating customer tax document, some errors are being returned </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 400 </td><td> Tax Form type is not supported </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 500 </td><td> Catch-all exception where request was not processed due to an internal outage/issue. Consider other more specific errors before using this error </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 501 </td><td> Error when FdxVersion in Header is not one of those implemented at backend </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 503 </td><td> System is down for maintenance </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
     </table>
   */
  public ApiResponse<TaxStatement> createTaxFormWithHttpInfo(@javax.annotation.Nonnull String authorization, @javax.annotation.Nonnull UUID xFapiInteractionId, @javax.annotation.Nullable ActorType fdXAPIActorType, @javax.annotation.Nullable String fdXAPIDataProviderId, @javax.annotation.Nullable String fdXAPIDataRecipientId, @javax.annotation.Nullable TaxStatement taxStatement) throws ApiException {
    // Check required parameters
    if (authorization == null) {
      throw new ApiException(400, "Missing the required parameter 'authorization' when calling createTaxForm");
    }
    if (xFapiInteractionId == null) {
      throw new ApiException(400, "Missing the required parameter 'xFapiInteractionId' when calling createTaxForm");
    }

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

    String localVarAccept = apiClient.selectHeaderAccept("application/json");
    String localVarContentType = apiClient.selectHeaderContentType("application/json");
    String[] localVarAuthNames = new String[] {"OAuthFapi1Baseline"};
    GenericType<TaxStatement> localVarReturnType = new GenericType<TaxStatement>() {};
    return apiClient.invokeAPI("SubmitTaxFormsApi.createTaxForm", "/tax-forms", "POST", new ArrayList<>(), taxStatement,
                               localVarHeaderParams, new LinkedHashMap<>(), new LinkedHashMap<>(), localVarAccept, localVarContentType,
                               localVarAuthNames, localVarReturnType, false);
  }
  /**
   * Update tax form
   * Update tax document. Allows you to upload and replace binaries or json document
   * @param taxFormId The unique ID for this tax form or tax statement (required)
   * @param authorization The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources (required)
   * @param xFapiInteractionId Unique identifier for this interaction (required)
   * @param fdXAPIActorType Identifies whether the customer is present (USER) or it is a BATCH operation (optional)
   * @param fdXAPIDataProviderId ID for the financial institution responding to the request (optional)
   * @param fdXAPIDataRecipientId ID for the data recipient making the request (optional)
   * @param taxStatement  (optional)
   * @throws ApiException if fails to make API call
   * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
       <tr><td> 200 </td><td> Ok </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 206 </td><td> Partial Content success updating customer tax document, some errors are being returned </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 415 </td><td> Server does not support the content type uploaded </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
     </table>
   */
  public void updateTaxForm(@javax.annotation.Nonnull String taxFormId, @javax.annotation.Nonnull String authorization, @javax.annotation.Nonnull UUID xFapiInteractionId, @javax.annotation.Nullable ActorType fdXAPIActorType, @javax.annotation.Nullable String fdXAPIDataProviderId, @javax.annotation.Nullable String fdXAPIDataRecipientId, @javax.annotation.Nullable TaxStatement taxStatement) throws ApiException {
    updateTaxFormWithHttpInfo(taxFormId, authorization, xFapiInteractionId, fdXAPIActorType, fdXAPIDataProviderId, fdXAPIDataRecipientId, taxStatement);
  }

  /**
   * Update tax form
   * Update tax document. Allows you to upload and replace binaries or json document
   * @param taxFormId The unique ID for this tax form or tax statement (required)
   * @param authorization The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources (required)
   * @param xFapiInteractionId Unique identifier for this interaction (required)
   * @param fdXAPIActorType Identifies whether the customer is present (USER) or it is a BATCH operation (optional)
   * @param fdXAPIDataProviderId ID for the financial institution responding to the request (optional)
   * @param fdXAPIDataRecipientId ID for the data recipient making the request (optional)
   * @param taxStatement  (optional)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
       <tr><td> 200 </td><td> Ok </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 206 </td><td> Partial Content success updating customer tax document, some errors are being returned </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
       <tr><td> 415 </td><td> Server does not support the content type uploaded </td><td>  * x-fapi-interaction-id -  <br>  </td></tr>
     </table>
   */
  public ApiResponse<Void> updateTaxFormWithHttpInfo(@javax.annotation.Nonnull String taxFormId, @javax.annotation.Nonnull String authorization, @javax.annotation.Nonnull UUID xFapiInteractionId, @javax.annotation.Nullable ActorType fdXAPIActorType, @javax.annotation.Nullable String fdXAPIDataProviderId, @javax.annotation.Nullable String fdXAPIDataRecipientId, @javax.annotation.Nullable TaxStatement taxStatement) throws ApiException {
    // Check required parameters
    if (taxFormId == null) {
      throw new ApiException(400, "Missing the required parameter 'taxFormId' when calling updateTaxForm");
    }
    if (authorization == null) {
      throw new ApiException(400, "Missing the required parameter 'authorization' when calling updateTaxForm");
    }
    if (xFapiInteractionId == null) {
      throw new ApiException(400, "Missing the required parameter 'xFapiInteractionId' when calling updateTaxForm");
    }

    // Path parameters
    String localVarPath = "/tax-forms/{taxFormId}"
            .replaceAll("\\{taxFormId}", apiClient.escapeString(taxFormId.toString()));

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

    String localVarAccept = apiClient.selectHeaderAccept("application/json");
    String localVarContentType = apiClient.selectHeaderContentType("application/json", "application/pdf", "image/gif", "image/jpeg", "image/tiff", "image/png");
    String[] localVarAuthNames = new String[] {"OAuthFapi1Baseline"};
    return apiClient.invokeAPI("SubmitTaxFormsApi.updateTaxForm", localVarPath, "PUT", new ArrayList<>(), taxStatement,
                               localVarHeaderParams, new LinkedHashMap<>(), new LinkedHashMap<>(), localVarAccept, localVarContentType,
                               localVarAuthNames, null, false);
  }
}
