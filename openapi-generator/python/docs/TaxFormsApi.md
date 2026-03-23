# openapi_client.TaxFormsApi

All URIs are relative to *https://api.fi.com/fdx/v6*

Method | HTTP request | Description
------------- | ------------- | -------------
[**get_tax_form**](TaxFormsApi.md#get_tax_form) | **GET** /tax-forms/{taxFormId} | Retrieve tax form
[**search_for_tax_forms**](TaxFormsApi.md#search_for_tax_forms) | **GET** /tax-forms | Search tax forms


# **get_tax_form**
> bytearray get_tax_form(tax_form_id, authorization, x_fapi_interaction_id, accept, fdx_api_actor_type=fdx_api_actor_type, fdx_api_data_provider_id=fdx_api_data_provider_id, fdx_api_data_recipient_id=fdx_api_data_recipient_id, tax_data_type=tax_data_type)

Retrieve tax form

Get the form image or TaxStatement as json for a single tax document for the customer. Use [HTTP Accept request-header](https://www.w3.org/Protocols/rfc2616/rfc2616-sec14.html) to specify desired content types. See `AcceptHeader` definition for typical values

### Example

* Basic Authentication (TaxBasicAuth):
* OAuth Authentication (OAuthFapi1Advanced):

```python
import openapi_client
from openapi_client.models.actor_type import ActorType
from openapi_client.models.tax_data_type import TaxDataType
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

# Configure HTTP basic authorization: TaxBasicAuth
configuration = openapi_client.Configuration(
    username = os.environ["USERNAME"],
    password = os.environ["PASSWORD"]
)

configuration.access_token = os.environ["ACCESS_TOKEN"]

# Enter a context with an instance of the API client
with openapi_client.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = openapi_client.TaxFormsApi(api_client)
    tax_form_id = 'tax_form_id_example' # str | The unique ID for this tax form or tax statement
    authorization = 'Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkZEWCBUYXggVEYgUnVsZXMiLCJpYXQiOjE1MTYyMzkwMjJ9.SZGaxSt9EXqK1GbYTckZbygBDiqS1KaZybzzqf2VxOw' # str | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources
    x_fapi_interaction_id = UUID('c770aef3-6784-41f7-8e0e-ff5f97bddb3a') # UUID | Unique identifier for this interaction
    accept = 'Accept: application/json' # str | Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use `application/json` to request data, `application/pdf`, `application/zip` or `image/*` MIME-types to request images. In comma-separated array format using values typically from './fdxapi.components.yaml#/components/schemas/ContentTypes' enumeration. Use in combination with TaxDataTypeQuery parameter to request `application/json` responses in 'JSON' or 'BASE64_PDF' format for tax form data
    fdx_api_actor_type = openapi_client.ActorType() # ActorType | Identifies whether the customer is present (USER) or it is a BATCH operation (optional)
    fdx_api_data_provider_id = 'fdx_api_data_provider_id_example' # str | ID for the financial institution responding to the request (optional)
    fdx_api_data_recipient_id = 'fdx_api_data_recipient_id_example' # str | ID for the data recipient making the request (optional)
    tax_data_type = openapi_client.TaxDataType() # TaxDataType | Use taxDataType to request `application/json` tax form data response in 'JSON' or 'BASE64_PDF' format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting `application/json` response (optional)

    try:
        # Retrieve tax form
        api_response = api_instance.get_tax_form(tax_form_id, authorization, x_fapi_interaction_id, accept, fdx_api_actor_type=fdx_api_actor_type, fdx_api_data_provider_id=fdx_api_data_provider_id, fdx_api_data_recipient_id=fdx_api_data_recipient_id, tax_data_type=tax_data_type)
        print("The response of TaxFormsApi->get_tax_form:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling TaxFormsApi->get_tax_form: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **tax_form_id** | **str**| The unique ID for this tax form or tax statement | 
 **authorization** | **str**| The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources | 
 **x_fapi_interaction_id** | **UUID**| Unique identifier for this interaction | 
 **accept** | **str**| Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use &#x60;application/json&#x60; to request data, &#x60;application/pdf&#x60;, &#x60;application/zip&#x60; or &#x60;image/*&#x60; MIME-types to request images. In comma-separated array format using values typically from &#39;./fdxapi.components.yaml#/components/schemas/ContentTypes&#39; enumeration. Use in combination with TaxDataTypeQuery parameter to request &#x60;application/json&#x60; responses in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format for tax form data | 
 **fdx_api_actor_type** | [**ActorType**](.md)| Identifies whether the customer is present (USER) or it is a BATCH operation | [optional] 
 **fdx_api_data_provider_id** | **str**| ID for the financial institution responding to the request | [optional] 
 **fdx_api_data_recipient_id** | **str**| ID for the data recipient making the request | [optional] 
 **tax_data_type** | [**TaxDataType**](.md)| Use taxDataType to request &#x60;application/json&#x60; tax form data response in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting &#x60;application/json&#x60; response | [optional] 

### Return type

**bytearray**

### Authorization

[TaxBasicAuth](../README.md#TaxBasicAuth), [OAuthFapi1Advanced](../README.md#OAuthFapi1Advanced)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/pdf, application/zip, image/gif, image/jpeg, image/tiff, image/png, application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | The document image or TaxStatement as json for a single tax document for the customer. A single document can include multiple IRS tax forms and/or other reporting statements as delivered by providers |  * x-fapi-interaction-id -  <br>  |
**206** | Partial Content success retrieving a customer tax document, some errors are being returned |  * x-fapi-interaction-id -  <br>  |
**400** | Account ID is required for searching or validating authorization |  * x-fapi-interaction-id -  <br>  |
**404** | Tax Form for provided Tax Form ID was not found |  * x-fapi-interaction-id -  <br>  |
**406** | Content Type not Supported |  * x-fapi-interaction-id -  <br>  |
**409** | Tax forms are not currently available for this account or this year |  * x-fapi-interaction-id -  <br>  |
**500** | Catch-all exception where request was not processed due to an internal outage/issue. Consider other more specific errors before using this error |  * x-fapi-interaction-id -  <br>  |
**501** | Error when FdxVersion in Header is not one of those implemented at backend |  * x-fapi-interaction-id -  <br>  |
**503** | System is down for maintenance |  * x-fapi-interaction-id -  <br>  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **search_for_tax_forms**
> bytearray search_for_tax_forms(authorization, x_fapi_interaction_id, accept, fdx_api_actor_type=fdx_api_actor_type, fdx_api_data_provider_id=fdx_api_data_provider_id, fdx_api_data_recipient_id=fdx_api_data_recipient_id, account_id=account_id, tax_year=tax_year, tax_forms=tax_forms, tax_data_type=tax_data_type, result_type=result_type)

Search tax forms

Get the full lists of tax document data and tax form images available for a specific year for the current authorized customer

### Example

* Basic Authentication (TaxBasicAuth):
* OAuth Authentication (OAuthFapi1Advanced):

```python
import openapi_client
from openapi_client.models.actor_type import ActorType
from openapi_client.models.result_type import ResultType
from openapi_client.models.tax_data_type import TaxDataType
from openapi_client.models.tax_form_type import TaxFormType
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

# Configure HTTP basic authorization: TaxBasicAuth
configuration = openapi_client.Configuration(
    username = os.environ["USERNAME"],
    password = os.environ["PASSWORD"]
)

configuration.access_token = os.environ["ACCESS_TOKEN"]

# Enter a context with an instance of the API client
with openapi_client.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = openapi_client.TaxFormsApi(api_client)
    authorization = 'Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkZEWCBUYXggVEYgUnVsZXMiLCJpYXQiOjE1MTYyMzkwMjJ9.SZGaxSt9EXqK1GbYTckZbygBDiqS1KaZybzzqf2VxOw' # str | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources
    x_fapi_interaction_id = UUID('c770aef3-6784-41f7-8e0e-ff5f97bddb3a') # UUID | Unique identifier for this interaction
    accept = 'Accept: application/json' # str | Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use `application/json` to request data, `application/pdf`, `application/zip` or `image/*` MIME-types to request images. In comma-separated array format using values typically from './fdxapi.components.yaml#/components/schemas/ContentTypes' enumeration. Use in combination with TaxDataTypeQuery parameter to request `application/json` responses in 'JSON' or 'BASE64_PDF' format for tax form data
    fdx_api_actor_type = openapi_client.ActorType() # ActorType | Identifies whether the customer is present (USER) or it is a BATCH operation (optional)
    fdx_api_data_provider_id = 'fdx_api_data_provider_id_example' # str | ID for the financial institution responding to the request (optional)
    fdx_api_data_recipient_id = 'fdx_api_data_recipient_id_example' # str | ID for the data recipient making the request (optional)
    account_id = 'account_id_example' # str | Account Identifier for use in searching or authorization. Optional (optional)
    tax_year = 56 # int | Tax year in which to search for tax forms. Optional (optional)
    tax_forms = [openapi_client.TaxFormType()] # List[TaxFormType] | One or more tax form type enums for the specific documents being requested. Comma separated (optional)
    tax_data_type = openapi_client.TaxDataType() # TaxDataType | Use taxDataType to request `application/json` tax form data response in 'JSON' or 'BASE64_PDF' format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting `application/json` response (optional)
    result_type = lightweight # ResultType | Flag to indicate if you want a lightweight array of metadata (AccountDescriptor or Tax or Operations) or full item details (Account or a Tax subclass or Availability details). If set to 'lightweight', should only return the fields associated with the metadata entity. This field is not required, defaults to lightweight (optional) (default to lightweight)

    try:
        # Search tax forms
        api_response = api_instance.search_for_tax_forms(authorization, x_fapi_interaction_id, accept, fdx_api_actor_type=fdx_api_actor_type, fdx_api_data_provider_id=fdx_api_data_provider_id, fdx_api_data_recipient_id=fdx_api_data_recipient_id, account_id=account_id, tax_year=tax_year, tax_forms=tax_forms, tax_data_type=tax_data_type, result_type=result_type)
        print("The response of TaxFormsApi->search_for_tax_forms:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling TaxFormsApi->search_for_tax_forms: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **authorization** | **str**| The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources | 
 **x_fapi_interaction_id** | **UUID**| Unique identifier for this interaction | 
 **accept** | **str**| Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use &#x60;application/json&#x60; to request data, &#x60;application/pdf&#x60;, &#x60;application/zip&#x60; or &#x60;image/*&#x60; MIME-types to request images. In comma-separated array format using values typically from &#39;./fdxapi.components.yaml#/components/schemas/ContentTypes&#39; enumeration. Use in combination with TaxDataTypeQuery parameter to request &#x60;application/json&#x60; responses in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format for tax form data | 
 **fdx_api_actor_type** | [**ActorType**](.md)| Identifies whether the customer is present (USER) or it is a BATCH operation | [optional] 
 **fdx_api_data_provider_id** | **str**| ID for the financial institution responding to the request | [optional] 
 **fdx_api_data_recipient_id** | **str**| ID for the data recipient making the request | [optional] 
 **account_id** | **str**| Account Identifier for use in searching or authorization. Optional | [optional] 
 **tax_year** | **int**| Tax year in which to search for tax forms. Optional | [optional] 
 **tax_forms** | [**List[TaxFormType]**](TaxFormType.md)| One or more tax form type enums for the specific documents being requested. Comma separated | [optional] 
 **tax_data_type** | [**TaxDataType**](.md)| Use taxDataType to request &#x60;application/json&#x60; tax form data response in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting &#x60;application/json&#x60; response | [optional] 
 **result_type** | [**ResultType**](.md)| Flag to indicate if you want a lightweight array of metadata (AccountDescriptor or Tax or Operations) or full item details (Account or a Tax subclass or Availability details). If set to &#39;lightweight&#39;, should only return the fields associated with the metadata entity. This field is not required, defaults to lightweight | [optional] [default to lightweight]

### Return type

**bytearray**

### Authorization

[TaxBasicAuth](../README.md#TaxBasicAuth), [OAuthFapi1Advanced](../README.md#OAuthFapi1Advanced)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/zip, application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Array of all the tax document data and tax form images available for the customer matching search criteria |  * x-fapi-interaction-id -  <br>  |
**206** | Partial Content success searching for customer Tax Data forms, some errors are being returned |  * x-fapi-interaction-id -  <br>  |
**400** | Request is invalid or parameter values are not supported |  * x-fapi-interaction-id -  <br>  |
**404** | Tax Form not Found |  * x-fapi-interaction-id -  <br>  |
**406** | Content Type not Supported |  * x-fapi-interaction-id -  <br>  |
**409** | Tax forms are not currently available for this account or this year |  * x-fapi-interaction-id -  <br>  |
**500** | Catch-all exception where request was not processed due to an internal outage/issue. Consider other more specific errors before using this error |  * x-fapi-interaction-id -  <br>  |
**501** | Error when FdxVersion in Header is not one of those implemented at backend |  * x-fapi-interaction-id -  <br>  |
**503** | System is down for maintenance |  * x-fapi-interaction-id -  <br>  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

