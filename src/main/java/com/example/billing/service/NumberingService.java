package com.example.billing.service;

import java.time.LocalDate;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Service;

@Service
public class NumberingService {

    public record NumberContext(String supplier, int sequence, LocalDate date) {}

    private final ExpressionParser parser = new SpelExpressionParser();

    public String preview(String pattern, String supplier) {
        Expression expression = parser.parseExpression(pattern);
        StandardEvaluationContext context = new StandardEvaluationContext(
            new NumberContext(supplier, 1042, LocalDate.now()));
        return String.valueOf(expression.getValue(context));
    }
}
