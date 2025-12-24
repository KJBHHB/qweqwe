### 使用指南

假定：

服务名：service-name

服务端口号：9999

Sentinel回调端口号：8722

#### 1、pom.xml

```xml
<groupId>zxb</groupId>
<artifactId>service-name</artifactId>
<version>1.0</version>
...
<properties>
    <server.port>9999</server.port>
</properties>
```

#### 2、application.yaml

```yaml
server:
  port: ${ENV_SERVER_PORT:9999}
...
spring:
  application:
    name: ${ENV_APPLICATION_NAME:service-name}
```

#### 3、config/cloud.yaml

```yaml
spring:
  cloud:
    sentinel:
      transport:
        port: ${ENV_SENTINEL_PORT:8722}
```

#### 4、文件名

```
service-template.bat -> ${artifactId}.bat
service-template.sh -> ${artifactId}.sh
```

