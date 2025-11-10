// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MatchesPattern.java

package javax.annotation;

import java.lang.annotation.Annotation;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.meta.TypeQualifierValidator;
import javax.annotation.meta.When;

public interface MatchesPattern
    extends Annotation
{
    public static class Checker
        implements TypeQualifierValidator
    {

        public When forConstantValue(MatchesPattern annotation, Object value)
        {
            Pattern p = Pattern.compile(annotation.value(), annotation.flags());
            if(p.matcher((String)value).matches())
                return When.ALWAYS;
            else
                return When.NEVER;
        }

        public volatile When forConstantValue(Annotation annotation, Object obj)
        {
            return forConstantValue((MatchesPattern)annotation, obj);
        }

        public Checker()
        {
        }
    }


    public abstract String value();

    public abstract int flags();
}
