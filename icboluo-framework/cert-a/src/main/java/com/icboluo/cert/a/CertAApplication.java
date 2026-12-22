package com.icboluo.cert.a;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * HTTPS 客户端 demo：使用信任库校验 cert-b 证书并发起 HTTPS 调用。
 */
@SpringBootApplication
public class CertAApplication {

    public static void main(String[] args) {
        SpringApplication.run(CertAApplication.class, args);
    }
}
