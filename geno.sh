#!/bin/zsh

# ##############################################################
# geno.sh
# Generate code using Open API Generator
# ##############################################################

function doCodeGen {

yamlPath=${1}
echo $yamlPath

language=${2}
echo $language

outDir=openapi-generator/${language}
echo $outDir

mkdir -p $outDir

openapi-generator generate \
 -c config.${language}.json \
 -g $language \
 -i $yamlPath \
 -o $outDir \
 --skip-validate-spec | tee report.openapi-generator.${language}.txt

echo Done generating $language code in $outDir

}

# Requires java 11+
# Adjust as necessary
# These may not be needed on your system
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk use java 11.0.15-zulu

# See https://openapi-generator.tech/docs/generators/ruby
# doCodeGen fdxapi.tax.yaml ruby

# See https://openapi-generator.tech/docs/generators/openapi
doCodeGen fdxapi.tax.yaml openapi

# See https://openapi-generator.tech/docs/generators/openapi-yaml
doCodeGen fdxapi.tax.yaml openapi-yaml

# https://openapi-generator.tech/docs/generators/typescript-angular
# doCodeGen fdxapi.tax.yaml typescript-angular

# https://openapi-generator.tech/docs/generators/csharp
# doCodeGen fdxapi.tax.yaml csharp

# https://openapi-generator.tech/docs/generators/java
# doCodeGen fdxapi.tax.yaml java

# https://openapi-generator.tech/docs/generators/python
# doCodeGen fdxapi.tax.yaml python
