import {argv} from 'node:process';
import fs from 'fs-extra'
import {replaceInFileSync} from 'replace-in-file'

const target = argv[2];
const projectName = argv[3];
const version = argv[4];
const server_url = argv[5];
const port = argv[6];
fs.copySync("./builder", `${target}/builder`, {
    filter: (src, dest) => {
      return !src.endsWith("deploy.js")
    }
  }
);
fs.copySync("./", `${target}`, {
    filter: (src, dest) => {
      return !(src.startsWith("node_modules") || src.startsWith("dist") || src.endsWith("package.json") || src.endsWith(".template") || src.endsWith("README.md") || src.startsWith("builder") || src.startsWith(".git"))
    }
  }
);
fs.copySync("./package.json.template", `${target}/package.json`);

replaceInFileSync({
  files:`${target}/package.json`,
  from: [/%project-name%/g,/%version%/g,/%server-url%/g,/%port%/g],
  to:[
    `${projectName}`,
    `${version}`,
    `${server_url}`,
    `${port}`
  ]
})
