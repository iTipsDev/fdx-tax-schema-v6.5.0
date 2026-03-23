# OpenapiClient::TaxFormsApi

All URIs are relative to *https://api.fi.com/fdx/v6*

| Method | HTTP request | Description |
| ------ | ------------ | ----------- |
| [**get_tax_form**](TaxFormsApi.md#get_tax_form) | **GET** /tax-forms/{taxFormId} | Retrieve tax form |
| [**search_for_tax_forms**](TaxFormsApi.md#search_for_tax_forms) | **GET** /tax-forms | Search tax forms |


## get_tax_form

> File get_tax_form(tax_form_id, authorization, x_fapi_interaction_id, accept, opts)

Retrieve tax form

Get the form image or TaxStatement as json for a single tax document for the customer. Use [HTTP Accept request-header](https://www.w3.org/Protocols/rfc2616/rfc2616-sec14.html) to specify desired content types. See `AcceptHeader` definition for typical values

### Examples

```ruby
require 'time'
require 'openapi_client'
# setup authorization
OpenapiClient.configure do |config|
  # Configure HTTP basic authorization: TaxBasicAuth
  config.username = 'YOUR USERNAME'
  config.password = 'YOUR PASSWORD'

  # Configure OAuth2 access token for authorization: OAuthFapi1Advanced
  config.access_token = 'YOUR ACCESS TOKEN'
end

api_instance = OpenapiClient::TaxFormsApi.new
tax_form_id = 'tax_form_id_example' # String | The unique ID for this tax form or tax statement
authorization = 'Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkZEWCBUYXggVEYgUnVsZXMiLCJpYXQiOjE1MTYyMzkwMjJ9.SZGaxSt9EXqK1GbYTckZbygBDiqS1KaZybzzqf2VxOw' # String | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources
x_fapi_interaction_id = 'c770aef3-6784-41f7-8e0e-ff5f97bddb3a' # String | Unique identifier for this interaction
accept = 'Accept: application/json' # String | Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use `application/json` to request data, `application/pdf`, `application/zip` or `image/*` MIME-types to request images. In comma-separated array format using values typically from './fdxapi.components.yaml#/components/schemas/ContentTypes' enumeration. Use in combination with TaxDataTypeQuery parameter to request `application/json` responses in 'JSON' or 'BASE64_PDF' format for tax form data
opts = {
  fdx_api_actor_type: OpenapiClient::ActorType::BATCH, # ActorType | Identifies whether the customer is present (USER) or it is a BATCH operation
  fdx_api_data_provider_id: 'fdx_api_data_provider_id_example', # String | ID for the financial institution responding to the request
  fdx_api_data_recipient_id: 'fdx_api_data_recipient_id_example', # String | ID for the data recipient making the request
  tax_data_type: OpenapiClient::TaxDataType::BASE64_PDF # TaxDataType | Use taxDataType to request `application/json` tax form data response in 'JSON' or 'BASE64_PDF' format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting `application/json` response
}

begin
  # Retrieve tax form
  result = api_instance.get_tax_form(tax_form_id, authorization, x_fapi_interaction_id, accept, opts)
  p result
rescue OpenapiClient::ApiError => e
  puts "Error when calling TaxFormsApi->get_tax_form: #{e}"
end
```

#### Using the get_tax_form_with_http_info variant

This returns an Array which contains the response data, status code and headers.

> <Array(File, Integer, Hash)> get_tax_form_with_http_info(tax_form_id, authorization, x_fapi_interaction_id, accept, opts)

```ruby
begin
  # Retrieve tax form
  data, status_code, headers = api_instance.get_tax_form_with_http_info(tax_form_id, authorization, x_fapi_interaction_id, accept, opts)
  p status_code # => 2xx
  p headers # => { ... }
  p data # => File
rescue OpenapiClient::ApiError => e
  puts "Error when calling TaxFormsApi->get_tax_form_with_http_info: #{e}"
end
```

### Parameters

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **tax_form_id** | **String** | The unique ID for this tax form or tax statement |  |
| **authorization** | **String** | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources |  |
| **x_fapi_interaction_id** | **String** | Unique identifier for this interaction |  |
| **accept** | **String** | Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use &#x60;application/json&#x60; to request data, &#x60;application/pdf&#x60;, &#x60;application/zip&#x60; or &#x60;image/*&#x60; MIME-types to request images. In comma-separated array format using values typically from &#39;./fdxapi.components.yaml#/components/schemas/ContentTypes&#39; enumeration. Use in combination with TaxDataTypeQuery parameter to request &#x60;application/json&#x60; responses in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format for tax form data |  |
| **fdx_api_actor_type** | [**ActorType**](.md) | Identifies whether the customer is present (USER) or it is a BATCH operation | [optional] |
| **fdx_api_data_provider_id** | **String** | ID for the financial institution responding to the request | [optional] |
| **fdx_api_data_recipient_id** | **String** | ID for the data recipient making the request | [optional] |
| **tax_data_type** | [**TaxDataType**](.md) | Use taxDataType to request &#x60;application/json&#x60; tax form data response in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting &#x60;application/json&#x60; response | [optional] |

### Return type

**File**

### Authorization

[TaxBasicAuth](../README.md#TaxBasicAuth), [OAuthFapi1Advanced](../README.md#OAuthFapi1Advanced)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/pdf, application/zip, image/gif, image/jpeg, image/tiff, image/png, application/json


## search_for_tax_forms

> File search_for_tax_forms(authorization, x_fapi_interaction_id, accept, opts)

Search tax forms

Get the full lists of tax document data and tax form images available for a specific year for the current authorized customer

### Examples

```ruby
require 'time'
require 'openapi_client'
# setup authorization
OpenapiClient.configure do |config|
  # Configure HTTP basic authorization: TaxBasicAuth
  config.username = 'YOUR USERNAME'
  config.password = 'YOUR PASSWORD'

  # Configure OAuth2 access token for authorization: OAuthFapi1Advanced
  config.access_token = 'YOUR ACCESS TOKEN'
end

api_instance = OpenapiClient::TaxFormsApi.new
authorization = 'Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkZEWCBUYXggVEYgUnVsZXMiLCJpYXQiOjE1MTYyMzkwMjJ9.SZGaxSt9EXqK1GbYTckZbygBDiqS1KaZybzzqf2VxOw' # String | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources
x_fapi_interaction_id = 'c770aef3-6784-41f7-8e0e-ff5f97bddb3a' # String | Unique identifier for this interaction
accept = 'Accept: application/json' # String | Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use `application/json` to request data, `application/pdf`, `application/zip` or `image/*` MIME-types to request images. In comma-separated array format using values typically from './fdxapi.components.yaml#/components/schemas/ContentTypes' enumeration. Use in combination with TaxDataTypeQuery parameter to request `application/json` responses in 'JSON' or 'BASE64_PDF' format for tax form data
opts = {
  fdx_api_actor_type: OpenapiClient::ActorType::BATCH, # ActorType | Identifies whether the customer is present (USER) or it is a BATCH operation
  fdx_api_data_provider_id: 'fdx_api_data_provider_id_example', # String | ID for the financial institution responding to the request
  fdx_api_data_recipient_id: 'fdx_api_data_recipient_id_example', # String | ID for the data recipient making the request
  account_id: 'account_id_example', # String | Account Identifier for use in searching or authorization. Optional
  tax_year: 56, # Integer | Tax year in which to search for tax forms. Optional
  tax_forms: [OpenapiClient::TaxFormType::BUSINESS_INCOME_STATEMENT], # Array<TaxFormType> | One or more tax form type enums for the specific documents being requested. Comma separated
  tax_data_type: OpenapiClient::TaxDataType::BASE64_PDF, # TaxDataType | Use taxDataType to request `application/json` tax form data response in 'JSON' or 'BASE64_PDF' format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting `application/json` response
  result_type: OpenapiClient::ResultType::DETAILS # ResultType | Flag to indicate if you want a lightweight array of metadata (AccountDescriptor or Tax or Operations) or full item details (Account or a Tax subclass or Availability details). If set to 'lightweight', should only return the fields associated with the metadata entity. This field is not required, defaults to lightweight
}

begin
  # Search tax forms
  result = api_instance.search_for_tax_forms(authorization, x_fapi_interaction_id, accept, opts)
  p result
rescue OpenapiClient::ApiError => e
  puts "Error when calling TaxFormsApi->search_for_tax_forms: #{e}"
end
```

#### Using the search_for_tax_forms_with_http_info variant

This returns an Array which contains the response data, status code and headers.

> <Array(File, Integer, Hash)> search_for_tax_forms_with_http_info(authorization, x_fapi_interaction_id, accept, opts)

```ruby
begin
  # Search tax forms
  data, status_code, headers = api_instance.search_for_tax_forms_with_http_info(authorization, x_fapi_interaction_id, accept, opts)
  p status_code # => 2xx
  p headers # => { ... }
  p data # => File
rescue OpenapiClient::ApiError => e
  puts "Error when calling TaxFormsApi->search_for_tax_forms_with_http_info: #{e}"
end
```

### Parameters

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **authorization** | **String** | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources |  |
| **x_fapi_interaction_id** | **String** | Unique identifier for this interaction |  |
| **accept** | **String** | Use the [Accept HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Accept) to indicate one or more content types to request for the search result response. Use &#x60;application/json&#x60; to request data, &#x60;application/pdf&#x60;, &#x60;application/zip&#x60; or &#x60;image/*&#x60; MIME-types to request images. In comma-separated array format using values typically from &#39;./fdxapi.components.yaml#/components/schemas/ContentTypes&#39; enumeration. Use in combination with TaxDataTypeQuery parameter to request &#x60;application/json&#x60; responses in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format for tax form data |  |
| **fdx_api_actor_type** | [**ActorType**](.md) | Identifies whether the customer is present (USER) or it is a BATCH operation | [optional] |
| **fdx_api_data_provider_id** | **String** | ID for the financial institution responding to the request | [optional] |
| **fdx_api_data_recipient_id** | **String** | ID for the data recipient making the request | [optional] |
| **account_id** | **String** | Account Identifier for use in searching or authorization. Optional | [optional] |
| **tax_year** | **Integer** | Tax year in which to search for tax forms. Optional | [optional] |
| **tax_forms** | [**Array&lt;TaxFormType&gt;**](TaxFormType.md) | One or more tax form type enums for the specific documents being requested. Comma separated | [optional] |
| **tax_data_type** | [**TaxDataType**](.md) | Use taxDataType to request &#x60;application/json&#x60; tax form data response in &#39;JSON&#39; or &#39;BASE64_PDF&#39; format. Omit if either format is acceptable. Used in combination with AcceptHeader requesting &#x60;application/json&#x60; response | [optional] |
| **result_type** | [**ResultType**](.md) | Flag to indicate if you want a lightweight array of metadata (AccountDescriptor or Tax or Operations) or full item details (Account or a Tax subclass or Availability details). If set to &#39;lightweight&#39;, should only return the fields associated with the metadata entity. This field is not required, defaults to lightweight | [optional][default to &#39;lightweight&#39;] |

### Return type

**File**

### Authorization

[TaxBasicAuth](../README.md#TaxBasicAuth), [OAuthFapi1Advanced](../README.md#OAuthFapi1Advanced)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/zip, application/json

