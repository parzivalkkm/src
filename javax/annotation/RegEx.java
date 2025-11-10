// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegEx.java

package javax.annotation;

import java.lang.annotation.Annotation;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.meta.TypeQualifierValidator;
import javax.annotation.meta.When;

public interface RegEx
    extends Annotation
{
    public static class Checker
        implements TypeQualifierValidator
    {

        public When forConstantValue(RegEx annotation, Object value)
        {
            if(!(value instanceof String))
                return When.NEVER;
            try
            {
                Pattern.compile((String)value);
            }
            catch(PatternSyntaxException e)
            {
                return When.NEVER;
            }
            return When.ALWAYS;
        }

        public volatile When forConstantValue(Annotation annotation, Object obj)
        {
            return forConstantValue((RegEx)annotation, obj);
        }

        public Checker()
        {
        }
    }


    public abstract When when();
}
