// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Nonnegative.java

package javax.annotation;

import java.lang.annotation.Annotation;
import javax.annotation.meta.TypeQualifierValidator;
import javax.annotation.meta.When;

public interface Nonnegative
    extends Annotation
{
    public static class Checker
        implements TypeQualifierValidator
    {

        public When forConstantValue(Nonnegative annotation, Object v)
        {
            if(!(v instanceof Number))
                return When.NEVER;
            Number value = (Number)v;
            boolean isNegative;
            if(value instanceof Long)
                isNegative = value.longValue() < 0L;
            else
            if(value instanceof Double)
                isNegative = value.doubleValue() < 0.0D;
            else
            if(value instanceof Float)
                isNegative = value.floatValue() < 0.0F;
            else
                isNegative = value.intValue() < 0;
            if(isNegative)
                return When.NEVER;
            else
                return When.ALWAYS;
        }

        public volatile When forConstantValue(Annotation annotation, Object obj)
        {
            return forConstantValue((Nonnegative)annotation, obj);
        }

        public Checker()
        {
        }
    }


    public abstract When when();
}
