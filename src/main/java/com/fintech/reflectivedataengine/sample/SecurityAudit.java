package com.fintech.reflectivedataengine.sample;

import com.fintech.reflectivedataengine.annotations.Column;
import com.fintech.reflectivedataengine.annotations.FileSource;
import com.fintech.reflectivedataengine.annotations.NotNull;
import com.fintech.reflectivedataengine.annotations.Range;
import com.fintech.reflectivedataengine.annotations.Regex;

/**
 * Example POJO representing a security audit record in a semicolon-delimited file.
 * <p>
 * Expected format: {@code ipAddress;severity}
 * </p>
 */
@FileSource(delimiter = ";")
public class SecurityAudit {

    @Column(index = 0, name = "ip")
    @NotNull(message = "IP address is required")
    @Regex(
            pattern = "^(25[0-5]|2[0-4][0-9]|[0-1]?[0-9]?[0-9])\\.(25[0-5]|2[0-4][0-9]|[0-1]?[0-9]?[0-9])\\.(25[0-5]|2[0-4][0-9]|[0-1]?[0-9]?[0-9])\\.(25[0-5]|2[0-4][0-9]|[0-1]?[0-9]?[0-9])$",
            message = "IP address format is invalid"
    )
    private String ipAddress;

    @Column(index = 1, name = "severity")
    @Range(min = 1, max = 5, message = "Severity must be between 1 and 5")
    private int severity;

    public SecurityAudit() {
    }

    /**
     * Returns the IP address in the audit record.
     *
     * @return IP address
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * Returns the severity level of the audit record.
     *
     * @return severity value
     */
    public int getSeverity() {
        return severity;
    }
}
