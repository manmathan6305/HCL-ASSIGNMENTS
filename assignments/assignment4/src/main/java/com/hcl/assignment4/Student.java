package com.hcl.assignment4;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

/**
 * Immutable student record using Apache Commons Lang for input normalization and validation.
 */
public record Student(String id, String name, int marks) {

    public Student {
        id = StringUtils.upperCase(StringUtils.trimToNull(id));
        name = StringUtils.normalizeSpace(name);

        Validate.notBlank(id, "Student ID must not be blank.");
        Validate.notBlank(name, "Student name must not be blank.");
        Validate.inclusiveBetween(0, 100, marks, "Marks must be between 0 and 100, got: %d", marks);
    }
}
