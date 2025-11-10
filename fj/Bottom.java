// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Bottom.java

package fj;


// Referenced classes of package fj:
//            Show, P1, F

public final class Bottom
{

    private Bottom()
    {
        throw new UnsupportedOperationException();
    }

    public static Error undefined()
    {
        return error("undefined");
    }

    public static Error error(String s)
    {
        throw new Error(s);
    }

    public static P1 error_(String s)
    {
        return new P1(s) {

            public Object _1()
            {
                throw new Error(s);
            }

            final String val$s;

            
            {
                s = s1;
                super();
            }
        }
;
    }

    public static F errorF(String s)
    {
        return new F(s) {

            public Object f(Object a)
            {
                throw new Error(s);
            }

            final String val$s;

            
            {
                s = s1;
                super();
            }
        }
;
    }

    public static Error decons(Object a, Show sa)
    {
        return error((new StringBuilder()).append("Deconstruction failure on type ").append(a.getClass()).append(" with value ").append(sa.show(a).toString()).toString());
    }

    public static Error decons(Class c)
    {
        return error((new StringBuilder()).append("Deconstruction failure on type ").append(c).toString());
    }

    public static F eToString()
    {
        return new F() {

            public String f(Throwable t)
            {
                return t.toString();
            }

            public volatile Object f(Object obj)
            {
                return f((Throwable)obj);
            }

        }
;
    }

    public static F eMessage()
    {
        return new F() {

            public String f(Throwable t)
            {
                return t.getMessage();
            }

            public volatile Object f(Object obj)
            {
                return f((Throwable)obj);
            }

        }
;
    }
}
