package com.practice.maven;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MathUtils {

    private static final Logger logger = LoggerFactory.getLogger(MathUtils.class);

    public int add(int a, int b) {
        logger.info("Adding {} and {}", a, b);
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }
}