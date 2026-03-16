package com.iflytek.astron.console.toolkit.common.anno;

import java.lang.annotation.*;

/**
 * @author fengrunzhi clliu19
 * @Date: 2025/3/15 09:15
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ExcelHeader {
    // Header name
    String value();

    /**
     * Sort value
     *
     * @return
     */
    int order() default Integer.MAX_VALUE;
}
