#!/bin/bash

awslocal sqs create-queue --queue-name establishment-queue

awslocal dynamodb create-table --table-name currencies --attribute-definitions AttributeName=id,AttributeType=S --key-schema AttributeName=id,KeyType=HASH --provisioned-throughput ReadCapacityUnits=1,WriteCapacityUnits=1 --region us-east-1