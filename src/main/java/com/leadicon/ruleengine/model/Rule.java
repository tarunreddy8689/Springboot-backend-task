
package com.leadicon.ruleengine.model;

import jakarta.validation.constraints.NotBlank;

public class Rule {

    @NotBlank(message = "Rule condition cannot be empty")
    private String condition;

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }
}
