// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Characters.java

package fj.function;

import fj.*;

public final class Characters
{

    private Characters()
    {
        throw new UnsupportedOperationException();
    }

    public static final F toString = new F() {

        public String f(Character c)
        {
            return Character.toString(c.charValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isLowerCase = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isLowerCase(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isUpperCase = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isUpperCase(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isTitleCase = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isTitleCase(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isDigit = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isDigit(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isDefined = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isDefined(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isLetter = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isLetter(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isLetterOrDigit = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isLetterOrDigit(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isJavaIdentifierStart = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isJavaIdentifierStart(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isJavaIdentifierPart = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isJavaIdentifierPart(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isUnicodeIdentifierStart = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isUnicodeIdentifierStart(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isUnicodeIdentifierPart = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isUnicodeIdentifierPart(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isIdentifierIgnorable = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isIdentifierIgnorable(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F toLowerCase = new F() {

        public Character f(Character ch)
        {
            return Character.valueOf(Character.toLowerCase(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F toUpperCase = new F() {

        public Character f(Character ch)
        {
            return Character.valueOf(Character.toUpperCase(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F toTitleCase = new F() {

        public Character f(Character ch)
        {
            return Character.valueOf(Character.toTitleCase(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F digit = Function.curry(new F2() {

        public Integer f(Character ch, Integer radix)
        {
            return Integer.valueOf(Character.digit(ch.charValue(), radix.intValue()));
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Character)obj, (Integer)obj1);
        }

    }
);
    public static final F getNumericValue = new F() {

        public Integer f(Character ch)
        {
            return Integer.valueOf(Character.getNumericValue(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isSpaceChar = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isSpaceChar(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isWhitespace = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isWhitespace(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isISOControl = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isISOControl(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F getType = new F() {

        public Integer f(Character ch)
        {
            return Integer.valueOf(Character.getType(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F getDirectionality = new F() {

        public Byte f(Character ch)
        {
            return Byte.valueOf(Character.getDirectionality(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isMirrored = new F() {

        public Boolean f(Character ch)
        {
            return Boolean.valueOf(Character.isMirrored(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F reverseBytes = new F() {

        public Character f(Character ch)
        {
            return Character.valueOf(Character.reverseBytes(ch.charValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F isNewLine = new F() {

        public Boolean f(Character c)
        {
            return Boolean.valueOf(c.charValue() == '\n');
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;

}
