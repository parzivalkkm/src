// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuleMemberValidator.java

package org.junit.internal.runners.rules;

import java.lang.reflect.Modifier;
import java.util.*;
import org.junit.ClassRule;
import org.junit.Rule;
import org.junit.rules.MethodRule;
import org.junit.rules.TestRule;
import org.junit.runners.model.FrameworkMember;
import org.junit.runners.model.TestClass;

// Referenced classes of package org.junit.internal.runners.rules:
//            ValidationError

public class RuleMemberValidator
{
    private static final class FieldMustBeATestRule
        implements RuleValidator
    {

        public void validate(FrameworkMember member, Class annotation, List errors)
        {
            if(!RuleMemberValidator.isTestRule(member))
                errors.add(new ValidationError(member, annotation, "must implement TestRule."));
        }

        private FieldMustBeATestRule()
        {
        }

    }

    private static final class MethodMustBeATestRule
        implements RuleValidator
    {

        public void validate(FrameworkMember member, Class annotation, List errors)
        {
            if(!RuleMemberValidator.isTestRule(member))
                errors.add(new ValidationError(member, annotation, "must return an implementation of TestRule."));
        }

        private MethodMustBeATestRule()
        {
        }

    }

    private static final class MethodMustBeARule
        implements RuleValidator
    {

        public void validate(FrameworkMember member, Class annotation, List errors)
        {
            if(!RuleMemberValidator.isRuleType(member))
                errors.add(new ValidationError(member, annotation, "must return an implementation of MethodRule or TestRule."));
        }

        private MethodMustBeARule()
        {
        }

    }

    private static final class FieldMustBeARule
        implements RuleValidator
    {

        public void validate(FrameworkMember member, Class annotation, List errors)
        {
            if(!RuleMemberValidator.isRuleType(member))
                errors.add(new ValidationError(member, annotation, "must implement MethodRule or TestRule."));
        }

        private FieldMustBeARule()
        {
        }

    }

    private static final class MemberMustBePublic
        implements RuleValidator
    {

        public void validate(FrameworkMember member, Class annotation, List errors)
        {
            if(!member.isPublic())
                errors.add(new ValidationError(member, annotation, "must be public."));
        }

        private MemberMustBePublic()
        {
        }

    }

    private static final class DeclaringClassMustBePublic
        implements RuleValidator
    {

        public void validate(FrameworkMember member, Class annotation, List errors)
        {
            if(!isDeclaringClassPublic(member))
                errors.add(new ValidationError(member, annotation, "must be declared in a public class."));
        }

        private boolean isDeclaringClassPublic(FrameworkMember member)
        {
            return Modifier.isPublic(member.getDeclaringClass().getModifiers());
        }

        private DeclaringClassMustBePublic()
        {
        }

    }

    private static final class MemberMustBeStatic
        implements RuleValidator
    {

        public void validate(FrameworkMember member, Class annotation, List errors)
        {
            if(!member.isStatic())
                errors.add(new ValidationError(member, annotation, "must be static."));
        }

        private MemberMustBeStatic()
        {
        }

    }

    private static final class MemberMustBeNonStaticOrAlsoClassRule
        implements RuleValidator
    {

        public void validate(FrameworkMember member, Class annotation, List errors)
        {
            boolean isMethodRuleMember = RuleMemberValidator.isMethodRule(member);
            boolean isClassRuleAnnotated = member.getAnnotation(org/junit/ClassRule) != null;
            if(member.isStatic() && (isMethodRuleMember || !isClassRuleAnnotated))
            {
                String message;
                if(RuleMemberValidator.isMethodRule(member))
                    message = "must not be static.";
                else
                    message = "must not be static or it must be annotated with @ClassRule.";
                errors.add(new ValidationError(member, annotation, message));
            }
        }

        private MemberMustBeNonStaticOrAlsoClassRule()
        {
        }

    }

    static interface RuleValidator
    {

        public abstract void validate(FrameworkMember frameworkmember, Class class1, List list);
    }

    private static class Builder
    {

        Builder forMethods()
        {
            methods = true;
            return this;
        }

        Builder withValidator(RuleValidator validator)
        {
            validators.add(validator);
            return this;
        }

        RuleMemberValidator build()
        {
            return new RuleMemberValidator(this);
        }

        private final Class annotation;
        private boolean methods;
        private final List validators;




        private Builder(Class annotation)
        {
            this.annotation = annotation;
            methods = false;
            validators = new ArrayList();
        }

    }


    RuleMemberValidator(Builder builder)
    {
        annotation = builder.annotation;
        methods = builder.methods;
        validatorStrategies = builder.validators;
    }

    public void validate(TestClass target, List errors)
    {
        List members = methods ? target.getAnnotatedMethods(annotation) : target.getAnnotatedFields(annotation);
        FrameworkMember each;
        for(Iterator i$ = members.iterator(); i$.hasNext(); validateMember(each, errors))
            each = (FrameworkMember)i$.next();

    }

    private void validateMember(FrameworkMember member, List errors)
    {
        RuleValidator strategy;
        for(Iterator i$ = validatorStrategies.iterator(); i$.hasNext(); strategy.validate(member, annotation, errors))
            strategy = (RuleValidator)i$.next();

    }

    private static Builder classRuleValidatorBuilder()
    {
        return new Builder(org/junit/ClassRule);
    }

    private static Builder testRuleValidatorBuilder()
    {
        return new Builder(org/junit/Rule);
    }

    private static boolean isRuleType(FrameworkMember member)
    {
        return isMethodRule(member) || isTestRule(member);
    }

    private static boolean isTestRule(FrameworkMember member)
    {
        return org/junit/rules/TestRule.isAssignableFrom(member.getType());
    }

    private static boolean isMethodRule(FrameworkMember member)
    {
        return org/junit/rules/MethodRule.isAssignableFrom(member.getType());
    }

    public static final RuleMemberValidator CLASS_RULE_VALIDATOR = classRuleValidatorBuilder().withValidator(new DeclaringClassMustBePublic()).withValidator(new MemberMustBeStatic()).withValidator(new MemberMustBePublic()).withValidator(new FieldMustBeATestRule()).build();
    public static final RuleMemberValidator RULE_VALIDATOR = testRuleValidatorBuilder().withValidator(new MemberMustBeNonStaticOrAlsoClassRule()).withValidator(new MemberMustBePublic()).withValidator(new FieldMustBeARule()).build();
    public static final RuleMemberValidator CLASS_RULE_METHOD_VALIDATOR = classRuleValidatorBuilder().forMethods().withValidator(new DeclaringClassMustBePublic()).withValidator(new MemberMustBeStatic()).withValidator(new MemberMustBePublic()).withValidator(new MethodMustBeATestRule()).build();
    public static final RuleMemberValidator RULE_METHOD_VALIDATOR = testRuleValidatorBuilder().forMethods().withValidator(new MemberMustBeNonStaticOrAlsoClassRule()).withValidator(new MemberMustBePublic()).withValidator(new MethodMustBeARule()).build();
    private final Class annotation;
    private final boolean methods;
    private final List validatorStrategies;




}
