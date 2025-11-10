// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Verify.java

package com.google.common.base;


// Referenced classes of package com.google.common.base:
//            VerifyException, Strings

public final class Verify
{

    public static void verify(boolean expression)
    {
        if(!expression)
            throw new VerifyException();
        else
            return;
    }

    public static transient void verify(boolean expression, String errorMessageTemplate, Object errorMessageArgs[])
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, errorMessageArgs));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, char p1)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, int p1)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, long p1)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, Object p1)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, char p1, char p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), Character.valueOf(p2)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, int p1, char p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), Character.valueOf(p2)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, long p1, char p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), Character.valueOf(p2)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, Object p1, char p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, Character.valueOf(p2)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, char p1, int p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), Integer.valueOf(p2)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, int p1, int p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), Integer.valueOf(p2)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, long p1, int p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), Integer.valueOf(p2)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, Object p1, int p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, Integer.valueOf(p2)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, char p1, long p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), Long.valueOf(p2)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, int p1, long p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), Long.valueOf(p2)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, long p1, long p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), Long.valueOf(p2)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, Object p1, long p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, Long.valueOf(p2)
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, char p1, Object p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), p2
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, int p1, Object p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), p2
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, long p1, Object p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), p2
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, Object p1, Object p2)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, p2
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, Object p1, Object p2, Object p3)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, p2, p3
            }));
        else
            return;
    }

    public static void verify(boolean expression, String errorMessageTemplate, Object p1, Object p2, Object p3, Object p4)
    {
        if(!expression)
            throw new VerifyException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, p2, p3, p4
            }));
        else
            return;
    }

    public static Object verifyNotNull(Object reference)
    {
        return verifyNotNull(reference, "expected a non-null reference", new Object[0]);
    }

    public static transient Object verifyNotNull(Object reference, String errorMessageTemplate, Object errorMessageArgs[])
    {
        verify(reference != null, errorMessageTemplate, errorMessageArgs);
        return reference;
    }

    private Verify()
    {
    }
}
