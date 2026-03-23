# openapi_client.SubmitTaxFormsApi

All URIs are relative to *https://api.fi.com/fdx/v6*

Method | HTTP request | Description
------------- | ------------- | -------------
[**create_tax_form**](SubmitTaxFormsApi.md#create_tax_form) | **POST** /tax-forms | Create tax form
[**update_tax_form**](SubmitTaxFormsApi.md#update_tax_form) | **PUT** /tax-forms/{taxFormId} | Update tax form


# **create_tax_form**
> TaxStatement create_tax_form(authorization, x_fapi_interaction_id, fdx_api_actor_type=fdx_api_actor_type, fdx_api_data_provider_id=fdx_api_data_provider_id, fdx_api_data_recipient_id=fdx_api_data_recipient_id, tax_statement=tax_statement)

Create tax form

Submit the data for a specific tax document

### Example

* OAuth Authentication (OAuthFapi1Baseline):

```python
import openapi_client
from openapi_client.models.actor_type import ActorType
from openapi_client.models.tax_statement import TaxStatement
from openapi_client.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://api.fi.com/fdx/v6
# See configuration.py for a list of all supported configuration parameters.
configuration = openapi_client.Configuration(
    host = "https://api.fi.com/fdx/v6"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

configuration.access_token = os.environ["ACCESS_TOKEN"]

# Enter a context with an instance of the API client
with openapi_client.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = openapi_client.SubmitTaxFormsApi(api_client)
    authorization = 'Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkZEWCBUYXggVEYgUnVsZXMiLCJpYXQiOjE1MTYyMzkwMjJ9.SZGaxSt9EXqK1GbYTckZbygBDiqS1KaZybzzqf2VxOw' # str | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources
    x_fapi_interaction_id = UUID('c770aef3-6784-41f7-8e0e-ff5f97bddb3a') # UUID | Unique identifier for this interaction
    fdx_api_actor_type = openapi_client.ActorType() # ActorType | Identifies whether the customer is present (USER) or it is a BATCH operation (optional)
    fdx_api_data_provider_id = 'fdx_api_data_provider_id_example' # str | ID for the financial institution responding to the request (optional)
    fdx_api_data_recipient_id = 'fdx_api_data_recipient_id_example' # str | ID for the data recipient making the request (optional)
    tax_statement = openapi_client.TaxStatement() # TaxStatement |  (optional)

    try:
        # Create tax form
        api_response = api_instance.create_tax_form(authorization, x_fapi_interaction_id, fdx_api_actor_type=fdx_api_actor_type, fdx_api_data_provider_id=fdx_api_data_provider_id, fdx_api_data_recipient_id=fdx_api_data_recipient_id, tax_statement=tax_statement)
        print("The response of SubmitTaxFormsApi->create_tax_form:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling SubmitTaxFormsApi->create_tax_form: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **authorization** | **str**| The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources | 
 **x_fapi_interaction_id** | **UUID**| Unique identifier for this interaction | 
 **fdx_api_actor_type** | [**ActorType**](.md)| Identifies whether the customer is present (USER) or it is a BATCH operation | [optional] 
 **fdx_api_data_provider_id** | **str**| ID for the financial institution responding to the request | [optional] 
 **fdx_api_data_recipient_id** | **str**| ID for the data recipient making the request | [optional] 
 **tax_statement** | [**TaxStatement**](TaxStatement.md)|  | [optional] 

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
**201** | Created document for the tax data submitted |  * x-fapi-interaction-id -  <br>  |
**206** | Partial Content success creating customer tax document, some errors are being returned |  * x-fapi-interaction-id -  <br>  |
**400** | Tax Form type is not supported |  * x-fapi-interaction-id -  <br>  |
**500** | Catch-all exception where request was not processed due to an internal outage/issue. Consider other more specific errors before using this error |  * x-fapi-interaction-id -  <br>  |
**501** | Error when FdxVersion in Header is not one of those implemented at backend |  * x-fapi-interaction-id -  <br>  |
**503** | System is down for maintenance |  * x-fapi-interaction-id -  <br>  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **update_tax_form**
> update_tax_form(tax_form_id, authorization, x_fapi_interaction_id, fdx_api_actor_type=fdx_api_actor_type, fdx_api_data_provider_id=fdx_api_data_provider_id, fdx_api_data_recipient_id=fdx_api_data_recipient_id, tax_statement=tax_statement)

Update tax form

Update tax document. Allows you to upload and replace binaries or json document

### Example

* OAuth Authentication (OAuthFapi1Baseline):

```python
import openapi_client
from openapi_client.models.actor_type import ActorType
from openapi_client.models.tax_statement import TaxStatement
from openapi_client.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://api.fi.com/fdx/v6
# See configuration.py for a list of all supported configuration parameters.
configuration = openapi_client.Configuration(
    host = "https://api.fi.com/fdx/v6"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

configuration.access_token = os.environ["ACCESS_TOKEN"]

# Enter a context with an instance of the API client
with openapi_client.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = openapi_client.SubmitTaxFormsApi(api_client)
    tax_form_id = 'tax_form_id_example' # str | The unique ID for this tax form or tax statement
    authorization = 'Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkZEWCBUYXggVEYgUnVsZXMiLCJpYXQiOjE1MTYyMzkwMjJ9.SZGaxSt9EXqK1GbYTckZbygBDiqS1KaZybzzqf2VxOw' # str | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources
    x_fapi_interaction_id = UUID('c770aef3-6784-41f7-8e0e-ff5f97bddb3a') # UUID | Unique identifier for this interaction
    fdx_api_actor_type = openapi_client.ActorType() # ActorType | Identifies whether the customer is present (USER) or it is a BATCH operation (optional)
    fdx_api_data_provider_id = 'fdx_api_data_provider_id_example' # str | ID for the financial institution responding to the request (optional)
    fdx_api_data_recipient_id = 'fdx_api_data_recipient_id_example' # str | ID for the data recipient making the request (optional)
    tax_statement = openapi_client.TaxStatement() # TaxStatement |  (optional)

    try:
        # Update tax form
        api_instance.update_tax_form(tax_form_id, authorization, x_fapi_interaction_id, fdx_api_actor_type=fdx_api_actor_type, fdx_api_data_provider_id=fdx_api_data_provider_id, fdx_api_data_recipient_id=fdx_api_data_recipient_id, tax_statement=tax_statement)
    except Exception as e:
        print("Exception when calling SubmitTaxFormsApi->update_tax_form: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **tax_form_id** | **str**| The unique ID for this tax form or tax statement | 
 **authorization** | **str**| The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources | 
 **x_fapi_interaction_id** | **UUID**| Unique identifier for this interaction | 
 **fdx_api_actor_type** | [**ActorType**](.md)| Identifies whether the customer is present (USER) or it is a BATCH operation | [optional] 
 **fdx_api_data_provider_id** | **str**| ID for the financial institution responding to the request | [optional] 
 **fdx_api_data_recipient_id** | **str**| ID for the data recipient making the request | [optional] 
 **tax_statement** | [**TaxStatement**](TaxStatement.md)|  | [optional] 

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
**200** | Ok |  * x-fapi-interaction-id -  <br>  |
**206** | Partial Content success updating customer tax document, some errors are being returned |  * x-fapi-interaction-id -  <br>  |
**415** | Server does not support the content type uploaded |  * x-fapi-interaction-id -  <br>  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

