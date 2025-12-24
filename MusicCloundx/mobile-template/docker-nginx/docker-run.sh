#!/bin/sh
docker run -d -p %port%:80 -e SERVER_URL=%server-url% --name %project-name% --restart=always %project-name%:%version%
