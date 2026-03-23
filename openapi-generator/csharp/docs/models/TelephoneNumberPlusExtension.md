# Org.OpenAPITools.Model.TelephoneNumberPlusExtension
A telephone number that can contain optional text for an arbitrary length telephone extension number

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Type** | **TelephoneNumberPurpose** |  | [optional] 
**Country** | **string** | Country calling codes defined by ITU-T recommendations E.123 and E.164, such as &#39;+1&#39; for United States and Canada, see [List_of_country_calling_codes](https://en.wikipedia.org/wiki/List_of_country_calling_codes) | [optional] 
**Number** | **string** | Telephone subscriber number defined by ITU-T recommendation E.164 | [optional] 
**Network** | **TelephoneNetwork** |  | [optional] 
**Primary** | **bool** | Whether this is the primary and first telephone number to call | [optional] 
**Extension** | **string** | An arbitrary length telephone number extension | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

