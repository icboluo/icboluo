package com.icboluo.cert.b;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * HTTPS 服务端 demo：提供基于自签名证书的 TLS 接口。
 */
@SpringBootApplication
public class CertBApplication {

    public static void main(String[] args) {
        SpringApplication.run(CertBApplication.class, args);
    }
}
