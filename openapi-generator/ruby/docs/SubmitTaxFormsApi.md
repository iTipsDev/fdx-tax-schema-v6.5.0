# OpenapiClient::SubmitTaxFormsApi

All URIs are relative to *https://api.fi.com/fdx/v6*

| Method | HTTP request | Description |
| ------ | ------------ | ----------- |
| [**create_tax_form**](SubmitTaxFormsApi.md#create_tax_form) | **POST** /tax-forms | Create tax form |
| [**update_tax_form**](SubmitTaxFormsApi.md#update_tax_form) | **PUT** /tax-forms/{taxFormId} | Update tax form |


## create_tax_form

> <TaxStatement> create_tax_form(authorization, x_fapi_interaction_id, opts)

Create tax form

Submit the data for a specific tax document

### Examples

```ruby
require 'time'
require 'openapi_client'
# setup authorization
OpenapiClient.configure do |config|
  # Configure OAuth2 access token for authorization: OAuthFapi1Baseline
  config.access_token = 'YOUR ACCESS TOKEN'
end

api_instance = OpenapiClient::SubmitTaxFormsApi.new
authorization = 'Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkZEWCBUYXggVEYgUnVsZXMiLCJpYXQiOjE1MTYyMzkwMjJ9.SZGaxSt9EXqK1GbYTckZbygBDiqS1KaZybzzqf2VxOw' # String | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources
x_fapi_interaction_id = 'c770aef3-6784-41f7-8e0e-ff5f97bddb3a' # String | Unique identifier for this interaction
opts = {
  fdx_api_actor_type: OpenapiClient::ActorType::BATCH, # ActorType | Identifies whether the customer is present (USER) or it is a BATCH operation
  fdx_api_data_provider_id: 'fdx_api_data_provider_id_example', # String | ID for the financial institution responding to the request
  fdx_api_data_recipient_id: 'fdx_api_data_recipient_id_example', # String | ID for the data recipient making the request
  tax_statement: OpenapiClient::TaxStatement.new # TaxStatement | 
}

begin
  # Create tax form
  result = api_instance.create_tax_form(authorization, x_fapi_interaction_id, opts)
  p result
rescue OpenapiClient::ApiError => e
  puts "Error when calling SubmitTaxFormsApi->create_tax_form: #{e}"
end
```

#### Using the create_tax_form_with_http_info variant

This returns an Array which contains the response data, status code and headers.

> <Array(<TaxStatement>, Integer, Hash)> create_tax_form_with_http_info(authorization, x_fapi_interaction_id, opts)

```ruby
begin
  # Create tax form
  data, status_code, headers = api_instance.create_tax_form_with_http_info(authorization, x_fapi_interaction_id, opts)
  p status_code # => 2xx
  p headers # => { ... }
  p data # => <TaxStatement>
rescue OpenapiClient::ApiError => e
  puts "Error when calling SubmitTaxFormsApi->create_tax_form_with_http_info: #{e}"
end
```

### Parameters

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **authorization** | **String** | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources |  |
| **x_fapi_interaction_id** | **String** | Unique identifier for this interaction |  |
| **fdx_api_actor_type** | [**ActorType**](.md) | Identifies whether the customer is present (USER) or it is a BATCH operation | [optional] |
| **fdx_api_data_provider_id** | **String** | ID for the financial institution responding to the request | [optional] |
| **fdx_api_data_recipient_id** | **String** | ID for the data recipient making the request | [optional] |
| **tax_statement** | [**TaxStatement**](TaxStatement.md) |  | [optional] |

### Return type

[**TaxStatement**](TaxStatement.md)

### Authorization

[OAuthFapi1Baseline](../README.md#OAuthFapi1Baseline)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


## update_tax_form

> update_tax_form(tax_form_id, authorization, x_fapi_interaction_id, opts)

Update tax form

Update tax document. Allows you to upload and replace binaries or json document

### Examples

```ruby
require 'time'
require 'openapi_client'
# setup authorization
OpenapiClient.configure do |config|
  # Configure OAuth2 access token for authorization: OAuthFapi1Baseline
  config.access_token = 'YOUR ACCESS TOKEN'
end

api_instance = OpenapiClient::SubmitTaxFormsApi.new
tax_form_id = 'tax_form_id_example' # String | The unique ID for this tax form or tax statement
authorization = 'Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkZEWCBUYXggVEYgUnVsZXMiLCJpYXQiOjE1MTYyMzkwMjJ9.SZGaxSt9EXqK1GbYTckZbygBDiqS1KaZybzzqf2VxOw' # String | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources
x_fapi_interaction_id = 'c770aef3-6784-41f7-8e0e-ff5f97bddb3a' # String | Unique identifier for this interaction
opts = {
  fdx_api_actor_type: OpenapiClient::ActorType::BATCH, # ActorType | Identifies whether the customer is present (USER) or it is a BATCH operation
  fdx_api_data_provider_id: 'fdx_api_data_provider_id_example', # String | ID for the financial institution responding to the request
  fdx_api_data_recipient_id: 'fdx_api_data_recipient_id_example', # String | ID for the data recipient making the request
  tax_statement: OpenapiClient::TaxStatement.new # TaxStatement | 
}

begin
  # Update tax form
  api_instance.update_tax_form(tax_form_id, authorization, x_fapi_interaction_id, opts)
rescue OpenapiClient::ApiError => e
  puts "Error when calling SubmitTaxFormsApi->update_tax_form: #{e}"
end
```

#### Using the update_tax_form_with_http_info variant

This returns an Array which contains the response data (`nil` in this case), status code and headers.

> <Array(nil, Integer, Hash)> update_tax_form_with_http_info(tax_form_id, authorization, x_fapi_interaction_id, opts)

```ruby
begin
  # Update tax form
  data, status_code, headers = api_instance.update_tax_form_with_http_info(tax_form_id, authorization, x_fapi_interaction_id, opts)
  p status_code # => 2xx
  p headers # => { ... }
  p data # => nil
rescue OpenapiClient::ApiError => e
  puts "Error when calling SubmitTaxFormsApi->update_tax_form_with_http_info: #{e}"
end
```

### Parameters

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **tax_form_id** | **String** | The unique ID for this tax form or tax statement |  |
| **authorization** | **String** | The [Authorization HTTP request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) provides credentials to allow access to a protected resources |  |
| **x_fapi_interaction_id** | **String** | Unique identifier for this interaction |  |
| **fdx_api_actor_type** | [**ActorType**](.md) | Identifies whether the customer is present (USER) or it is a BATCH operation | [optional] |
| **fdx_api_data_provider_id** | **String** | ID for the financial institution responding to the request | [optional] |
| **fdx_api_data_recipient_id** | **String** | ID for the data recipient making the request | [optional] |
| **tax_statement** | [**TaxStatement**](TaxStatement.md) |  | [optional] |

### Return type

nil (empty response body)

### Authorization

[OAuthFapi1Baseline](../README.md#OAuthFapi1Baseline)

### HTTP request headers

- **Content-Type**: application/json, application/pdf, image/gif, image/jpeg, image/tiff, image/png
- **Accept**: application/json

