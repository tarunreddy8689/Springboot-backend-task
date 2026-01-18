
package com.leadicon.ruleengine.service;

import com.leadicon.ruleengine.model.Rule;
import com.leadicon.ruleengine.model.Transaction;
import org.springframework.stereotype.Service;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import java.util.ArrayList;
import java.util.List;

@Service
public class RuleService {

    private final List<Rule> rules = new ArrayList<>();
    private final ScriptEngine engine;

    public RuleService() {
        ScriptEngineManager manager = new ScriptEngineManager();
        engine = manager.getEngineByName("JavaScript");
    }

    public void addRules(List<Rule> ruleList) {
        rules.addAll(ruleList);
    }

    public List<Rule> getRules() {
        return rules;
    }

    public List<Transaction> evaluate(List<Transaction> transactions) {
        if (rules.isEmpty()) {
            throw new RuntimeException("No rules configured");
        }

        List<Transaction> matched = new ArrayList<>();

        for (Transaction tx : transactions) {
            for (Rule rule : rules) {
                try {
                    engine.put("amount", tx.getAmount());
                    engine.put("type", tx.getType());
                    engine.put("category", tx.getCategory());

                    Boolean result = (Boolean) engine.eval(rule.getCondition());
                    if (Boolean.TRUE.equals(result)) {
                        matched.add(tx);
                        break;
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Invalid rule syntax: " + rule.getCondition());
                }
            }
        }
        return matched;
    }
}
