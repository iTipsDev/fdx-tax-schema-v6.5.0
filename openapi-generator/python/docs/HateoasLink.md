# HateoasLink

REST application constraint (Hypermedia As The Engine Of Application State)

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**href** | **str** | URL to invoke the action on the resource | 
**action** | [**HttpAction**](HttpAction.md) |  | [optional] 
**rel** | **str** | Relation of this link to its containing entity, as defined by and with many example relation values at [IETF RFC5988](https://datatracker.ietf.org/doc/html/rfc5988) | [optional] 
**types** | [**List[ContentTypes]**](ContentTypes.md) | Content-types that can be used in the Accept header | [optional] 

## Example

```python
from openapi_client.models.hateoas_link import HateoasLink

# TODO update the JSON string below
json = "{}"
# create an instance of HateoasLink from a JSON string
hateoas_link_instance = HateoasLink.from_json(json)
# print the JSON string representation of the object
print(HateoasLink.to_json())

# convert the object into a dict
hateoas_link_dict = hateoas_link_instance.to_dict()
# create an instance of HateoasLink from a dict
hateoas_link_from_dict = HateoasLink.from_dict(hateoas_link_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


