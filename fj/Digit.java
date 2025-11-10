// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Digit.java

package fj;

import fj.data.Option;

// Referenced classes of package fj:
//            F

public final class Digit extends Enum
{

    public static Digit[] values()
    {
        return (Digit[])$VALUES.clone();
    }

    public static Digit valueOf(String name)
    {
        return (Digit)Enum.valueOf(fj/Digit, name);
    }

    private Digit(String s, int i)
    {
        super(s, i);
    }

    public long toLong()
    {
        static class _cls5
        {

            static final int $SwitchMap$fj$Digit[];

            static 
            {
                $SwitchMap$fj$Digit = new int[Digit.values().length];
                try
                {
                    $SwitchMap$fj$Digit[Digit._0.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$fj$Digit[Digit._1.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$fj$Digit[Digit._2.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$fj$Digit[Digit._3.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$fj$Digit[Digit._4.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$fj$Digit[Digit._5.ordinal()] = 6;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$fj$Digit[Digit._6.ordinal()] = 7;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$fj$Digit[Digit._7.ordinal()] = 8;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$fj$Digit[Digit._8.ordinal()] = 9;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls5..SwitchMap.fj.Digit[ordinal()])
        {
        case 1: // '\001'
            return 0L;

        case 2: // '\002'
            return 1L;

        case 3: // '\003'
            return 2L;

        case 4: // '\004'
            return 3L;

        case 5: // '\005'
            return 4L;

        case 6: // '\006'
            return 5L;

        case 7: // '\007'
            return 6L;

        case 8: // '\b'
            return 7L;

        case 9: // '\t'
            return 8L;
        }
        return 9L;
    }

    public char toChar()
    {
        switch(_cls5..SwitchMap.fj.Digit[ordinal()])
        {
        case 1: // '\001'
            return '0';

        case 2: // '\002'
            return '1';

        case 3: // '\003'
            return '2';

        case 4: // '\004'
            return '3';

        case 5: // '\005'
            return '4';

        case 6: // '\006'
            return '5';

        case 7: // '\007'
            return '6';

        case 8: // '\b'
            return '7';

        case 9: // '\t'
            return '8';
        }
        return '9';
    }

    public static Digit fromLong(long i)
    {
        long x = Math.abs(i) % 10L;
        return x != 0L ? x != 1L ? x != 2L ? x != 3L ? x != 4L ? x != 5L ? x != 6L ? x != 7L ? x != 8L ? _9 : _8 : _7 : _6 : _5 : _4 : _3 : _2 : _1 : _0;
    }

    public static Option fromChar(char c)
    {
        switch(c)
        {
        case 48: // '0'
            return Option.some(_0);

        case 49: // '1'
            return Option.some(_1);

        case 50: // '2'
            return Option.some(_2);

        case 51: // '3'
            return Option.some(_3);

        case 52: // '4'
            return Option.some(_4);

        case 53: // '5'
            return Option.some(_5);

        case 54: // '6'
            return Option.some(_6);

        case 55: // '7'
            return Option.some(_7);

        case 56: // '8'
            return Option.some(_8);

        case 57: // '9'
            return Option.some(_9);
        }
        return Option.none();
    }

    public static final Digit _0;
    public static final Digit _1;
    public static final Digit _2;
    public static final Digit _3;
    public static final Digit _4;
    public static final Digit _5;
    public static final Digit _6;
    public static final Digit _7;
    public static final Digit _8;
    public static final Digit _9;
    public static final F toLong = new F() {

        public Long f(Digit d)
        {
            return Long.valueOf(d.toLong());
        }

        public volatile Object f(Object obj)
        {
            return f((Digit)obj);
        }

    }
;
    public static final F fromLong = new F() {

        public Digit f(Long i)
        {
            return Digit.fromLong(i.longValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Long)obj);
        }

    }
;
    public static final F toChar = new F() {

        public Character f(Digit d)
        {
            return Character.valueOf(d.toChar());
        }

        public volatile Object f(Object obj)
        {
            return f((Digit)obj);
        }

    }
;
    public static final F fromChar = new F() {

        public Option f(Character c)
        {
            return Digit.fromChar(c.charValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    private static final Digit $VALUES[];

    static 
    {
        _0 = new Digit("_0", 0);
        _1 = new Digit("_1", 1);
        _2 = new Digit("_2", 2);
        _3 = new Digit("_3", 3);
        _4 = new Digit("_4", 4);
        _5 = new Digit("_5", 5);
        _6 = new Digit("_6", 6);
        _7 = new Digit("_7", 7);
        _8 = new Digit("_8", 8);
        _9 = new Digit("_9", 9);
        $VALUES = (new Digit[] {
            _0, _1, _2, _3, _4, _5, _6, _7, _8, _9
        });
    }
}
