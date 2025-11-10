// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Strings.java

package fj.function;

import fj.*;
import fj.data.Option;
import fj.data.Stream;

// Referenced classes of package fj.function:
//            Characters, Booleans

public final class Strings
{

    private Strings()
    {
        throw new UnsupportedOperationException();
    }

    public static final F isNotNullOrBlank = new F() {

        public Boolean f(String a)
        {
            return Boolean.valueOf(((Boolean)Strings.isNotNullOrEmpty.f(a)).booleanValue() && Stream.fromString(a).find(Booleans.not(Characters.isWhitespace)).isSome());
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F isNullOrBlank = new F() {

        public Boolean f(String a)
        {
            return Boolean.valueOf(((Boolean)Strings.isNullOrEmpty.f(a)).booleanValue() || Stream.fromString(a).find(Booleans.not(Characters.isWhitespace)).isNone());
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F isNotNullOrEmpty = new F() {

        public Boolean f(String a)
        {
            return Boolean.valueOf(a != null && a.length() > 0);
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F isNullOrEmpty = new F() {

        public Boolean f(String a)
        {
            return Boolean.valueOf(a == null || a.length() == 0);
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F isEmpty = new F() {

        public Boolean f(String s)
        {
            return Boolean.valueOf(s.length() == 0);
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F length = new F() {

        public Integer f(String s)
        {
            return Integer.valueOf(s.length());
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F contains = Function.curry(new F2() {

        public Boolean f(String s1, String s2)
        {
            return Boolean.valueOf(s2.contains(s1));
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((String)obj, (String)obj1);
        }

    }
);
    public static final F matches = Function.curry(new F2() {

        public Boolean f(String s1, String s2)
        {
            return Boolean.valueOf(s2.matches(s1));
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((String)obj, (String)obj1);
        }

    }
);

}
