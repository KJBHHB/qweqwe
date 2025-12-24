#!/bin/sh
gunzip -c %project-name%:%version%.tar.gz | docker load
