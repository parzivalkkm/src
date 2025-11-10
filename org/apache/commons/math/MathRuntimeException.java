// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MathRuntimeException.java

package org.apache.commons.math;

import java.io.*;
import java.text.MessageFormat;
import java.text.ParseException;
import java.util.*;

public class MathRuntimeException extends RuntimeException
{

    public transient MathRuntimeException(String pattern, Object arguments[])
    {
        this.pattern = pattern;
        this.arguments = arguments != null ? (Object[])((Object []) (arguments)).clone() : new Object[0];
    }

    public MathRuntimeException(Throwable rootCause)
    {
        super(rootCause);
        pattern = getMessage();
        arguments = new Object[0];
    }

    public transient MathRuntimeException(Throwable rootCause, String pattern, Object arguments[])
    {
        super(rootCause);
        this.pattern = pattern;
        this.arguments = arguments != null ? (Object[])((Object []) (arguments)).clone() : new Object[0];
    }

    private static String translate(String s, Locale locale)
    {
        try
        {
            ResourceBundle bundle = ResourceBundle.getBundle("org.apache.commons.math.MessagesResources", locale);
            if(bundle.getLocale().getLanguage().equals(locale.getLanguage()))
                return bundle.getString(s);
        }
        catch(MissingResourceException mre) { }
        return s;
    }

    private static transient String buildMessage(Locale locale, String pattern, Object arguments[])
    {
        return pattern != null ? (new MessageFormat(translate(pattern, locale), locale)).format(((Object) (arguments))) : "";
    }

    public String getPattern()
    {
        return pattern;
    }

    public Object[] getArguments()
    {
        return (Object[])((Object []) (arguments)).clone();
    }

    public String getMessage(Locale locale)
    {
        return buildMessage(locale, pattern, arguments);
    }

    public String getMessage()
    {
        return getMessage(Locale.US);
    }

    public String getLocalizedMessage()
    {
        return getMessage(Locale.getDefault());
    }

    public void printStackTrace()
    {
        printStackTrace(System.err);
    }

    public void printStackTrace(PrintStream out)
    {
        synchronized(out)
        {
            PrintWriter pw = new PrintWriter(out, false);
            printStackTrace(pw);
            pw.flush();
        }
    }

    public static transient ArithmeticException createArithmeticException(String pattern, Object arguments[])
    {
        return new ArithmeticException(pattern, arguments) {

            public String getMessage()
            {
                return MathRuntimeException.buildMessage(Locale.US, pattern, arguments);
            }

            public String getLocalizedMessage()
            {
                return MathRuntimeException.buildMessage(Locale.getDefault(), pattern, arguments);
            }

            private static final long serialVersionUID = 0x6aefe47f63eb0433L;
            final String val$pattern;
            final Object val$arguments[];

            
            {
                pattern = s;
                arguments = aobj;
                super();
            }
        }
;
    }

    public static transient ArrayIndexOutOfBoundsException createArrayIndexOutOfBoundsException(String pattern, Object arguments[])
    {
        return new ArrayIndexOutOfBoundsException(pattern, arguments) {

            public String getMessage()
            {
                return MathRuntimeException.buildMessage(Locale.US, pattern, arguments);
            }

            public String getLocalizedMessage()
            {
                return MathRuntimeException.buildMessage(Locale.getDefault(), pattern, arguments);
            }

            private static final long serialVersionUID = 0xd0e36e66ffd61062L;
            final String val$pattern;
            final Object val$arguments[];

            
            {
                pattern = s;
                arguments = aobj;
                super();
            }
        }
;
    }

    public static transient EOFException createEOFException(String pattern, Object arguments[])
    {
        return new EOFException(pattern, arguments) {

            public String getMessage()
            {
                return MathRuntimeException.buildMessage(Locale.US, pattern, arguments);
            }

            public String getLocalizedMessage()
            {
                return MathRuntimeException.buildMessage(Locale.getDefault(), pattern, arguments);
            }

            private static final long serialVersionUID = 0x3e0d8cb4d6fa028L;
            final String val$pattern;
            final Object val$arguments[];

            
            {
                pattern = s;
                arguments = aobj;
                super();
            }
        }
;
    }

    public static IOException createIOException(Throwable rootCause)
    {
        IOException ioe = new IOException(rootCause.getLocalizedMessage());
        ioe.initCause(rootCause);
        return ioe;
    }

    public static transient IllegalArgumentException createIllegalArgumentException(String pattern, Object arguments[])
    {
        return new IllegalArgumentException(pattern, arguments) {

            public String getMessage()
            {
                return MathRuntimeException.buildMessage(Locale.US, pattern, arguments);
            }

            public String getLocalizedMessage()
            {
                return MathRuntimeException.buildMessage(Locale.getDefault(), pattern, arguments);
            }

            private static final long serialVersionUID = 0xa50659563d70c5a7L;
            final String val$pattern;
            final Object val$arguments[];

            
            {
                pattern = s;
                arguments = aobj;
                super();
            }
        }
;
    }

    public static IllegalArgumentException createIllegalArgumentException(Throwable rootCause)
    {
        IllegalArgumentException iae = new IllegalArgumentException(rootCause.getLocalizedMessage());
        iae.initCause(rootCause);
        return iae;
    }

    public static transient IllegalStateException createIllegalStateException(String pattern, Object arguments[])
    {
        return new IllegalStateException(pattern, arguments) {

            public String getMessage()
            {
                return MathRuntimeException.buildMessage(Locale.US, pattern, arguments);
            }

            public String getLocalizedMessage()
            {
                return MathRuntimeException.buildMessage(Locale.getDefault(), pattern, arguments);
            }

            private static final long serialVersionUID = 0xfead9cc4c5f42628L;
            final String val$pattern;
            final Object val$arguments[];

            
            {
                pattern = s;
                arguments = aobj;
                super();
            }
        }
;
    }

    public static transient ConcurrentModificationException createConcurrentModificationException(String pattern, Object arguments[])
    {
        return new ConcurrentModificationException(pattern, arguments) {

            public String getMessage()
            {
                return MathRuntimeException.buildMessage(Locale.US, pattern, arguments);
            }

            public String getLocalizedMessage()
            {
                return MathRuntimeException.buildMessage(Locale.getDefault(), pattern, arguments);
            }

            private static final long serialVersionUID = 0x552139672cf5394dL;
            final String val$pattern;
            final Object val$arguments[];

            
            {
                pattern = s;
                arguments = aobj;
                super();
            }
        }
;
    }

    public static transient NoSuchElementException createNoSuchElementException(String pattern, Object arguments[])
    {
        return new NoSuchElementException(pattern, arguments) {

            public String getMessage()
            {
                return MathRuntimeException.buildMessage(Locale.US, pattern, arguments);
            }

            public String getLocalizedMessage()
            {
                return MathRuntimeException.buildMessage(Locale.getDefault(), pattern, arguments);
            }

            private static final long serialVersionUID = 0x655dfde319582f87L;
            final String val$pattern;
            final Object val$arguments[];

            
            {
                pattern = s;
                arguments = aobj;
                super();
            }
        }
;
    }

    public static transient NullPointerException createNullPointerException(String pattern, Object arguments[])
    {
        return new NullPointerException(pattern, arguments) {

            public String getMessage()
            {
                return MathRuntimeException.buildMessage(Locale.US, pattern, arguments);
            }

            public String getLocalizedMessage()
            {
                return MathRuntimeException.buildMessage(Locale.getDefault(), pattern, arguments);
            }

            private static final long serialVersionUID = 0xd5510f1742ae22e0L;
            final String val$pattern;
            final Object val$arguments[];

            
            {
                pattern = s;
                arguments = aobj;
                super();
            }
        }
;
    }

    public static transient ParseException createParseException(int offset, String pattern, Object arguments[])
    {
        return new ParseException(null, offset, pattern, arguments) {

            public String getMessage()
            {
                return MathRuntimeException.buildMessage(Locale.US, pattern, arguments);
            }

            public String getLocalizedMessage()
            {
                return MathRuntimeException.buildMessage(Locale.getDefault(), pattern, arguments);
            }

            private static final long serialVersionUID = 0xf0af929dc6a1d849L;
            final String val$pattern;
            final Object val$arguments[];

            
            {
                pattern = s;
                arguments = aobj;
                super(x0, x1);
            }
        }
;
    }

    public static RuntimeException createInternalError(Throwable cause)
    {
        String pattern = "internal error, please fill a bug report at {0}";
        String argument = "https://issues.apache.org/jira/browse/MATH";
        return new RuntimeException() {

            public String getMessage()
            {
                return MathRuntimeException.buildMessage(Locale.US, "internal error, please fill a bug report at {0}", new Object[] {
                    "https://issues.apache.org/jira/browse/MATH"
                });
            }

            public String getLocalizedMessage()
            {
                return MathRuntimeException.buildMessage(Locale.getDefault(), "internal error, please fill a bug report at {0}", new Object[] {
                    "https://issues.apache.org/jira/browse/MATH"
                });
            }

            private static final long serialVersionUID = 0xfd32d4737aa901f8L;

        }
;
    }

    private static final long serialVersionUID = 0xb8d230ce0d661ebcL;
    private final String pattern;
    private final Object arguments[];

}
