package com.fintech.reflectivedataengine.sample;

import com.fintech.reflectivedataengine.annotations.Column;
import com.fintech.reflectivedataengine.annotations.FileSource;
import com.fintech.reflectivedataengine.annotations.NotNull;
import com.fintech.reflectivedataengine.annotations.Range;
import com.fintech.reflectivedataengine.annotations.Regex;

/**
 * Example POJO representing a customer update record in a comma-delimited file.
 * <p>
 * Expected format: {@code name,email,age}
 * </p>
 */
@FileSource(delimiter = ",")
public class CustomerUpdate {

    @Column(index = 0, name = "name")
    @NotNull(message = "Name is required")
    private String name;

    @Column(index = 1, name = "email")
    @NotNull(message = "Email is required")
    @Regex(pattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", message = "Email format is invalid")
    private String email;

    @Column(index = 2, name = "age")
    @Range(min = 0, max = 130, message = "Age must be between 0 and 130")
    private int age;

    public CustomerUpdate() {
    }

    /**
     * Returns the customer name.
     *
     * @return customer name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the customer email address.
     *
     * @return customer email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Returns the customer age.
     *
     * @return age
     */
    public int getAge() {
        return age;
    }
}
