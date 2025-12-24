#!/bin/sh
docker build -f Dockerfile --rm -t %project-name%:%version% .
