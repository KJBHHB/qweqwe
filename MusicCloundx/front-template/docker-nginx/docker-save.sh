#!/bin/sh
docker save %project-name%:%version% | gzip > %project-name%:%version%.tar.gz
