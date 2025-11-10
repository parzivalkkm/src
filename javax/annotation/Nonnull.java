// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Nonnull.java

package javax.annotation;

import java.lang.annotation.Annotation;
import javax.annotation.meta.TypeQualifierValidator;
import javax.annotation.meta.When;

public interface Nonnull
    extends Annotation
{
    public static class Checker
        implements TypeQualifierValidator
    {

        public When forConstantValue(Nonnull qualifierArgument, Object value)
        {
            if(value == null)
                return When.NEVER;
            else
                return When.ALWAYS;
        }

        public volatile When forConstantValue(Annotation annotation, Object obj)
        {
            return forConstantValue((Nonnull)annotation, obj);
        }

        public Checker()
        {
        }
    }


    public abstract When when();
}
