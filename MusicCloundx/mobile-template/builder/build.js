import fs from 'fs-extra'
import {replaceInFileSync} from 'replace-in-file'
fs.copy("./docker-nginx","./dist").then(() => {
  replaceInFileSync({
    files:'./dist/*.sh',
    from: [/%project-name%/g,/%version%/g,/%server-url%/g,/%port%/g],
    to:[
      `${process.env.npm_package_name}`,
      `${process.env.npm_package_version}`,
      `${process.env.npm_package_config_server_url}`,
      `${process.env.npm_package_config_port}`
    ]
  })
}).catch(err => {
  console.error(err)
})
