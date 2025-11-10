// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DfpField.java

package org.apache.commons.math3.dfp;

import org.apache.commons.math3.Field;

// Referenced classes of package org.apache.commons.math3.dfp:
//            Dfp

public class DfpField
    implements Field
{
    public static final class RoundingMode extends Enum
    {

        public static RoundingMode[] values()
        {
            return (RoundingMode[])$VALUES.clone();
        }

        public static RoundingMode valueOf(String name)
        {
            return (RoundingMode)Enum.valueOf(org/apache/commons/math3/dfp/DfpField$RoundingMode, name);
        }

        public static final RoundingMode ROUND_DOWN;
        public static final RoundingMode ROUND_UP;
        public static final RoundingMode ROUND_HALF_UP;
        public static final RoundingMode ROUND_HALF_DOWN;
        public static final RoundingMode ROUND_HALF_EVEN;
        public static final RoundingMode ROUND_HALF_ODD;
        public static final RoundingMode ROUND_CEIL;
        public static final RoundingMode ROUND_FLOOR;
        private static final RoundingMode $VALUES[];

        static 
        {
            ROUND_DOWN = new RoundingMode("ROUND_DOWN", 0);
            ROUND_UP = new RoundingMode("ROUND_UP", 1);
            ROUND_HALF_UP = new RoundingMode("ROUND_HALF_UP", 2);
            ROUND_HALF_DOWN = new RoundingMode("ROUND_HALF_DOWN", 3);
            ROUND_HALF_EVEN = new RoundingMode("ROUND_HALF_EVEN", 4);
            ROUND_HALF_ODD = new RoundingMode("ROUND_HALF_ODD", 5);
            ROUND_CEIL = new RoundingMode("ROUND_CEIL", 6);
            ROUND_FLOOR = new RoundingMode("ROUND_FLOOR", 7);
            $VALUES = (new RoundingMode[] {
                ROUND_DOWN, ROUND_UP, ROUND_HALF_UP, ROUND_HALF_DOWN, ROUND_HALF_EVEN, ROUND_HALF_ODD, ROUND_CEIL, ROUND_FLOOR
            });
        }

        private RoundingMode(String s, int i)
        {
            super(s, i);
        }
    }


    public DfpField(int decimalDigits)
    {
        this(decimalDigits, true);
    }

    private DfpField(int decimalDigits, boolean computeConstants)
    {
        radixDigits = decimalDigits >= 13 ? (decimalDigits + 3) / 4 : 4;
        rMode = RoundingMode.ROUND_HALF_EVEN;
        ieeeFlags = 0;
        zero = new Dfp(this, 0);
        one = new Dfp(this, 1);
        two = new Dfp(this, 2);
        if(computeConstants)
        {
            synchronized(org/apache/commons/math3/dfp/DfpField)
            {
                computeStringConstants(decimalDigits >= 67 ? 3 * decimalDigits : 200);
                sqr2 = new Dfp(this, sqr2String);
                sqr2Split = split(sqr2String);
                sqr2Reciprocal = new Dfp(this, sqr2ReciprocalString);
                sqr3 = new Dfp(this, sqr3String);
                sqr3Reciprocal = new Dfp(this, sqr3ReciprocalString);
                pi = new Dfp(this, piString);
                piSplit = split(piString);
                e = new Dfp(this, eString);
                eSplit = split(eString);
                ln2 = new Dfp(this, ln2String);
                ln2Split = split(ln2String);
                ln5 = new Dfp(this, ln5String);
                ln5Split = split(ln5String);
                ln10 = new Dfp(this, ln10String);
            }
        } else
        {
            sqr2 = null;
            sqr2Split = null;
            sqr2Reciprocal = null;
            sqr3 = null;
            sqr3Reciprocal = null;
            pi = null;
            piSplit = null;
            e = null;
            eSplit = null;
            ln2 = null;
            ln2Split = null;
            ln5 = null;
            ln5Split = null;
            ln10 = null;
        }
    }

    public int getRadixDigits()
    {
        return radixDigits;
    }

    public void setRoundingMode(RoundingMode mode)
    {
        rMode = mode;
    }

    public RoundingMode getRoundingMode()
    {
        return rMode;
    }

    public int getIEEEFlags()
    {
        return ieeeFlags;
    }

    public void clearIEEEFlags()
    {
        ieeeFlags = 0;
    }

    public void setIEEEFlags(int flags)
    {
        ieeeFlags = flags & 0x1f;
    }

    public void setIEEEFlagsBits(int bits)
    {
        ieeeFlags |= bits & 0x1f;
    }

    public Dfp newDfp()
    {
        return new Dfp(this);
    }

    public Dfp newDfp(byte x)
    {
        return new Dfp(this, x);
    }

    public Dfp newDfp(int x)
    {
        return new Dfp(this, x);
    }

    public Dfp newDfp(long x)
    {
        return new Dfp(this, x);
    }

    public Dfp newDfp(double x)
    {
        return new Dfp(this, x);
    }

    public Dfp newDfp(Dfp d)
    {
        return new Dfp(d);
    }

    public Dfp newDfp(String s)
    {
        return new Dfp(this, s);
    }

    public Dfp newDfp(byte sign, byte nans)
    {
        return new Dfp(this, sign, nans);
    }

    public Dfp getZero()
    {
        return zero;
    }

    public Dfp getOne()
    {
        return one;
    }

    public Class getRuntimeClass()
    {
        return org/apache/commons/math3/dfp/Dfp;
    }

    public Dfp getTwo()
    {
        return two;
    }

    public Dfp getSqr2()
    {
        return sqr2;
    }

    public Dfp[] getSqr2Split()
    {
        return (Dfp[])sqr2Split.clone();
    }

    public Dfp getSqr2Reciprocal()
    {
        return sqr2Reciprocal;
    }

    public Dfp getSqr3()
    {
        return sqr3;
    }

    public Dfp getSqr3Reciprocal()
    {
        return sqr3Reciprocal;
    }

    public Dfp getPi()
    {
        return pi;
    }

    public Dfp[] getPiSplit()
    {
        return (Dfp[])piSplit.clone();
    }

    public Dfp getE()
    {
        return e;
    }

    public Dfp[] getESplit()
    {
        return (Dfp[])eSplit.clone();
    }

    public Dfp getLn2()
    {
        return ln2;
    }

    public Dfp[] getLn2Split()
    {
        return (Dfp[])ln2Split.clone();
    }

    public Dfp getLn5()
    {
        return ln5;
    }

    public Dfp[] getLn5Split()
    {
        return (Dfp[])ln5Split.clone();
    }

    public Dfp getLn10()
    {
        return ln10;
    }

    private Dfp[] split(String a)
    {
        Dfp result[] = new Dfp[2];
        boolean leading = true;
        int sp = 0;
        int sig = 0;
        char buf[] = new char[a.length()];
        for(int i = 0; i < buf.length; i++)
        {
            buf[i] = a.charAt(i);
            if(buf[i] >= '1' && buf[i] <= '9')
                leading = false;
            if(buf[i] == '.')
            {
                sig += (400 - sig) % 4;
                leading = false;
            }
            if(sig == (radixDigits / 2) * 4)
            {
                sp = i;
                break;
            }
            if(buf[i] >= '0' && buf[i] <= '9' && !leading)
                sig++;
        }

        result[0] = new Dfp(this, new String(buf, 0, sp));
        for(int i = 0; i < buf.length; i++)
        {
            buf[i] = a.charAt(i);
            if(buf[i] >= '0' && buf[i] <= '9' && i < sp)
                buf[i] = '0';
        }

        result[1] = new Dfp(this, new String(buf));
        return result;
    }

    private static void computeStringConstants(int highPrecisionDecimalDigits)
    {
        if(sqr2String == null || sqr2String.length() < highPrecisionDecimalDigits - 3)
        {
            DfpField highPrecisionField = new DfpField(highPrecisionDecimalDigits, false);
            Dfp highPrecisionOne = new Dfp(highPrecisionField, 1);
            Dfp highPrecisionTwo = new Dfp(highPrecisionField, 2);
            Dfp highPrecisionThree = new Dfp(highPrecisionField, 3);
            Dfp highPrecisionSqr2 = highPrecisionTwo.sqrt();
            sqr2String = highPrecisionSqr2.toString();
            sqr2ReciprocalString = highPrecisionOne.divide(highPrecisionSqr2).toString();
            Dfp highPrecisionSqr3 = highPrecisionThree.sqrt();
            sqr3String = highPrecisionSqr3.toString();
            sqr3ReciprocalString = highPrecisionOne.divide(highPrecisionSqr3).toString();
            piString = computePi(highPrecisionOne, highPrecisionTwo, highPrecisionThree).toString();
            eString = computeExp(highPrecisionOne, highPrecisionOne).toString();
            ln2String = computeLn(highPrecisionTwo, highPrecisionOne, highPrecisionTwo).toString();
            ln5String = computeLn(new Dfp(highPrecisionField, 5), highPrecisionOne, highPrecisionTwo).toString();
            ln10String = computeLn(new Dfp(highPrecisionField, 10), highPrecisionOne, highPrecisionTwo).toString();
        }
    }

    private static Dfp computePi(Dfp one, Dfp two, Dfp three)
    {
        Dfp sqrt2 = two.sqrt();
        Dfp yk = sqrt2.subtract(one);
        Dfp four = two.add(two);
        Dfp two2kp3 = two;
        Dfp ak = two.multiply(three.subtract(two.multiply(sqrt2)));
        int i = 1;
        do
        {
            if(i >= 20)
                break;
            Dfp ykM1 = yk;
            Dfp y2 = yk.multiply(yk);
            Dfp oneMinusY4 = one.subtract(y2.multiply(y2));
            Dfp s = oneMinusY4.sqrt().sqrt();
            yk = one.subtract(s).divide(one.add(s));
            two2kp3 = two2kp3.multiply(four);
            Dfp p = one.add(yk);
            Dfp p2 = p.multiply(p);
            ak = ak.multiply(p2.multiply(p2)).subtract(two2kp3.multiply(yk).multiply(one.add(yk).add(yk.multiply(yk))));
            if(yk.equals(ykM1))
                break;
            i++;
        } while(true);
        return one.divide(ak);
    }

    public static Dfp computeExp(Dfp a, Dfp one)
    {
        Dfp y = new Dfp(one);
        Dfp py = new Dfp(one);
        Dfp f = new Dfp(one);
        Dfp fi = new Dfp(one);
        Dfp x = new Dfp(one);
        int i = 0;
        do
        {
            if(i >= 10000)
                break;
            x = x.multiply(a);
            y = y.add(x.divide(f));
            fi = fi.add(one);
            f = f.multiply(fi);
            if(y.equals(py))
                break;
            py = new Dfp(y);
            i++;
        } while(true);
        return y;
    }

    public static Dfp computeLn(Dfp a, Dfp one, Dfp two)
    {
        int den = 1;
        Dfp x = a.add(new Dfp(a.getField(), -1)).divide(a.add(one));
        Dfp y = new Dfp(x);
        Dfp num = new Dfp(x);
        Dfp py = new Dfp(y);
        int i = 0;
        do
        {
            if(i >= 10000)
                break;
            num = num.multiply(x);
            num = num.multiply(x);
            den += 2;
            Dfp t = num.divide(den);
            y = y.add(t);
            if(y.equals(py))
                break;
            py = new Dfp(y);
            i++;
        } while(true);
        return y.multiply(two);
    }

    public volatile Object getOne()
    {
        return getOne();
    }

    public volatile Object getZero()
    {
        return getZero();
    }

    public static final int FLAG_INVALID = 1;
    public static final int FLAG_DIV_ZERO = 2;
    public static final int FLAG_OVERFLOW = 4;
    public static final int FLAG_UNDERFLOW = 8;
    public static final int FLAG_INEXACT = 16;
    private static String sqr2String;
    private static String sqr2ReciprocalString;
    private static String sqr3String;
    private static String sqr3ReciprocalString;
    private static String piString;
    private static String eString;
    private static String ln2String;
    private static String ln5String;
    private static String ln10String;
    private final int radixDigits;
    private final Dfp zero;
    private final Dfp one;
    private final Dfp two;
    private final Dfp sqr2;
    private final Dfp sqr2Split[];
    private final Dfp sqr2Reciprocal;
    private final Dfp sqr3;
    private final Dfp sqr3Reciprocal;
    private final Dfp pi;
    private final Dfp piSplit[];
    private final Dfp e;
    private final Dfp eSplit[];
    private final Dfp ln2;
    private final Dfp ln2Split[];
    private final Dfp ln5;
    private final Dfp ln5Split[];
    private final Dfp ln10;
    private RoundingMode rMode;
    private int ieeeFlags;
}
