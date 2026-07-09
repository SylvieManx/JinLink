package org.dromara.demo.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import org.dromara.common.encrypt.annotation.EncryptField;
import org.dromara.common.encrypt.enumd.AlgorithmType;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("test_demo")
public class TestDemoEncrypt extends TestDemo {

    /**
     * key键（RSA 非对称加密，密钥从 mybatis-encryptor 全局配置读取）
     */
    @EncryptField(algorithm = AlgorithmType.RSA)
    private String testKey;

    /**
     * 值（AES 对称加密，密钥从 mybatis-encryptor 全局配置读取）
     */
    @EncryptField(algorithm = AlgorithmType.AES)
    private String value;

}
