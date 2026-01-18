
package com.leadicon.ruleengine.controller;

import com.leadicon.ruleengine.model.Rule;
import com.leadicon.ruleengine.model.Transaction;
import com.leadicon.ruleengine.service.RuleService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class RuleController {

    private final RuleService ruleService;

    public RuleController(RuleService ruleService) {
        this.ruleService = ruleService;
    }

    @PostMapping("/rules")
    public String addRules(@Valid @RequestBody List<Rule> rules) {
        ruleService.addRules(rules);
        return "Rules added successfully";
    }

    @GetMapping("/rules")
    public List<Rule> getRules() {
        return ruleService.getRules();
    }

    @PostMapping("/evaluate")
    public List<Transaction> evaluate(@Valid @RequestBody List<Transaction> transactions) {
        return ruleService.evaluate(transactions);
    }
}
