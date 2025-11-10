// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CoreMatchers.java

package org.hamcrest;

import org.hamcrest.core.AllOf;
import org.hamcrest.core.AnyOf;
import org.hamcrest.core.CombinableMatcher;
import org.hamcrest.core.DescribedAs;
import org.hamcrest.core.Every;
import org.hamcrest.core.Is;
import org.hamcrest.core.IsAnything;
import org.hamcrest.core.IsCollectionContaining;
import org.hamcrest.core.IsEqual;
import org.hamcrest.core.IsInstanceOf;
import org.hamcrest.core.IsNot;
import org.hamcrest.core.IsNull;
import org.hamcrest.core.IsSame;
import org.hamcrest.core.StringContains;
import org.hamcrest.core.StringEndsWith;
import org.hamcrest.core.StringStartsWith;

// Referenced classes of package org.hamcrest:
//            Matcher

public class CoreMatchers
{

    public CoreMatchers()
    {
    }

    public static Matcher allOf(Iterable matchers)
    {
        return AllOf.allOf(matchers);
    }

    public static transient Matcher allOf(Matcher matchers[])
    {
        return AllOf.allOf(matchers);
    }

    public static Matcher allOf(Matcher first, Matcher second)
    {
        return AllOf.allOf(first, second);
    }

    public static Matcher allOf(Matcher first, Matcher second, Matcher third)
    {
        return AllOf.allOf(first, second, third);
    }

    public static Matcher allOf(Matcher first, Matcher second, Matcher third, Matcher fourth)
    {
        return AllOf.allOf(first, second, third, fourth);
    }

    public static Matcher allOf(Matcher first, Matcher second, Matcher third, Matcher fourth, Matcher fifth)
    {
        return AllOf.allOf(first, second, third, fourth, fifth);
    }

    public static Matcher allOf(Matcher first, Matcher second, Matcher third, Matcher fourth, Matcher fifth, Matcher sixth)
    {
        return AllOf.allOf(first, second, third, fourth, fifth, sixth);
    }

    public static AnyOf anyOf(Iterable matchers)
    {
        return AnyOf.anyOf(matchers);
    }

    public static AnyOf anyOf(Matcher first, Matcher second, Matcher third)
    {
        return AnyOf.anyOf(first, second, third);
    }

    public static AnyOf anyOf(Matcher first, Matcher second, Matcher third, Matcher fourth)
    {
        return AnyOf.anyOf(first, second, third, fourth);
    }

    public static AnyOf anyOf(Matcher first, Matcher second, Matcher third, Matcher fourth, Matcher fifth)
    {
        return AnyOf.anyOf(first, second, third, fourth, fifth);
    }

    public static AnyOf anyOf(Matcher first, Matcher second, Matcher third, Matcher fourth, Matcher fifth, Matcher sixth)
    {
        return AnyOf.anyOf(first, second, third, fourth, fifth, sixth);
    }

    public static AnyOf anyOf(Matcher first, Matcher second)
    {
        return AnyOf.anyOf(first, second);
    }

    public static transient AnyOf anyOf(Matcher matchers[])
    {
        return AnyOf.anyOf(matchers);
    }

    public static org.hamcrest.core.CombinableMatcher.CombinableBothMatcher both(Matcher matcher)
    {
        return CombinableMatcher.both(matcher);
    }

    public static org.hamcrest.core.CombinableMatcher.CombinableEitherMatcher either(Matcher matcher)
    {
        return CombinableMatcher.either(matcher);
    }

    public static transient Matcher describedAs(String description, Matcher matcher, Object values[])
    {
        return DescribedAs.describedAs(description, matcher, values);
    }

    public static Matcher everyItem(Matcher itemMatcher)
    {
        return Every.everyItem(itemMatcher);
    }

    public static Matcher is(Object value)
    {
        return Is.is(value);
    }

    public static Matcher is(Matcher matcher)
    {
        return Is.is(matcher);
    }

    /**
     * @deprecated Method is is deprecated
     */

    public static Matcher is(Class type)
    {
        return Is.is(type);
    }

    public static Matcher isA(Class type)
    {
        return Is.isA(type);
    }

    public static Matcher anything()
    {
        return IsAnything.anything();
    }

    public static Matcher anything(String description)
    {
        return IsAnything.anything(description);
    }

    public static Matcher hasItem(Object item)
    {
        return IsCollectionContaining.hasItem(item);
    }

    public static Matcher hasItem(Matcher itemMatcher)
    {
        return IsCollectionContaining.hasItem(itemMatcher);
    }

    public static transient Matcher hasItems(Object items[])
    {
        return IsCollectionContaining.hasItems(items);
    }

    public static transient Matcher hasItems(Matcher itemMatchers[])
    {
        return IsCollectionContaining.hasItems(itemMatchers);
    }

    public static Matcher equalTo(Object operand)
    {
        return IsEqual.equalTo(operand);
    }

    public static Matcher any(Class type)
    {
        return IsInstanceOf.any(type);
    }

    public static Matcher instanceOf(Class type)
    {
        return IsInstanceOf.instanceOf(type);
    }

    public static Matcher not(Matcher matcher)
    {
        return IsNot.not(matcher);
    }

    public static Matcher not(Object value)
    {
        return IsNot.not(value);
    }

    public static Matcher nullValue()
    {
        return IsNull.nullValue();
    }

    public static Matcher nullValue(Class type)
    {
        return IsNull.nullValue(type);
    }

    public static Matcher notNullValue()
    {
        return IsNull.notNullValue();
    }

    public static Matcher notNullValue(Class type)
    {
        return IsNull.notNullValue(type);
    }

    public static Matcher sameInstance(Object target)
    {
        return IsSame.sameInstance(target);
    }

    public static Matcher theInstance(Object target)
    {
        return IsSame.theInstance(target);
    }

    public static Matcher containsString(String substring)
    {
        return StringContains.containsString(substring);
    }

    public static Matcher startsWith(String prefix)
    {
        return StringStartsWith.startsWith(prefix);
    }

    public static Matcher endsWith(String suffix)
    {
        return StringEndsWith.endsWith(suffix);
    }
}
