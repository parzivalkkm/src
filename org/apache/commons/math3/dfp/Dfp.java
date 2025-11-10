// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Dfp.java

package org.apache.commons.math3.dfp;

import java.util.Arrays;
import org.apache.commons.math3.Field;
import org.apache.commons.math3.RealFieldElement;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.dfp:
//            DfpField, DfpMath

public class Dfp
    implements RealFieldElement
{

    protected Dfp(DfpField field)
    {
        mant = new int[field.getRadixDigits()];
        sign = 1;
        exp = 0;
        nans = 0;
        this.field = field;
    }

    protected Dfp(DfpField field, byte x)
    {
        this(field, x);
    }

    protected Dfp(DfpField field, int x)
    {
        this(field, x);
    }

    protected Dfp(DfpField field, long x)
    {
        mant = new int[field.getRadixDigits()];
        nans = 0;
        this.field = field;
        boolean isLongMin = false;
        if(x == 0x8000000000000000L)
        {
            isLongMin = true;
            x++;
        }
        if(x < 0L)
        {
            sign = -1;
            x = -x;
        } else
        {
            sign = 1;
        }
        for(exp = 0; x != 0L; exp++)
        {
            System.arraycopy(mant, mant.length - exp, mant, mant.length - 1 - exp, exp);
            mant[mant.length - 1] = (int)(x % 10000L);
            x /= 10000L;
        }

        if(isLongMin)
        {
            int i = 0;
            do
            {
                if(i >= mant.length - 1)
                    break;
                if(mant[i] != 0)
                {
                    mant[i]++;
                    break;
                }
                i++;
            } while(true);
        }
    }

    protected Dfp(DfpField field, double x)
    {
        mant = new int[field.getRadixDigits()];
        sign = 1;
        exp = 0;
        nans = 0;
        this.field = field;
        long bits = Double.doubleToLongBits(x);
        long mantissa = bits & 0xfffffffffffffL;
        int exponent = (int)((bits & 0x7ff0000000000000L) >> 52) - 1023;
        if(exponent == -1023)
        {
            if(x == 0.0D)
            {
                if((bits & 0x8000000000000000L) != 0L)
                    sign = -1;
                return;
            }
            exponent++;
            for(; (mantissa & 0x10000000000000L) == 0L; mantissa <<= 1)
                exponent--;

            mantissa &= 0xfffffffffffffL;
        }
        if(exponent == 1024)
        {
            if(x != x)
            {
                sign = 1;
                nans = 3;
            } else
            if(x < 0.0D)
            {
                sign = -1;
                nans = 1;
            } else
            {
                sign = 1;
                nans = 1;
            }
            return;
        }
        Dfp xdfp = new Dfp(field, mantissa);
        xdfp = xdfp.divide(new Dfp(field, 0x10000000000000L)).add(field.getOne());
        xdfp = xdfp.multiply(DfpMath.pow(field.getTwo(), exponent));
        if((bits & 0x8000000000000000L) != 0L)
            xdfp = xdfp.negate();
        System.arraycopy(xdfp.mant, 0, mant, 0, mant.length);
        sign = xdfp.sign;
        exp = xdfp.exp;
        nans = xdfp.nans;
    }

    public Dfp(Dfp d)
    {
        mant = (int[])d.mant.clone();
        sign = d.sign;
        exp = d.exp;
        nans = d.nans;
        field = d.field;
    }

    protected Dfp(DfpField field, String s)
    {
        mant = new int[field.getRadixDigits()];
        sign = 1;
        exp = 0;
        nans = 0;
        this.field = field;
        boolean decimalFound = false;
        int rsize = 4;
        int offset = 4;
        char striped[] = new char[getRadixDigits() * 4 + 8];
        if(s.equals("Infinity"))
        {
            sign = 1;
            nans = 1;
            return;
        }
        if(s.equals("-Infinity"))
        {
            sign = -1;
            nans = 1;
            return;
        }
        if(s.equals("NaN"))
        {
            sign = 1;
            nans = 3;
            return;
        }
        int p = s.indexOf("e");
        if(p == -1)
            p = s.indexOf("E");
        int sciexp = 0;
        String fpdecimal;
        if(p != -1)
        {
            fpdecimal = s.substring(0, p);
            String fpexp = s.substring(p + 1);
            boolean negative = false;
            for(int i = 0; i < fpexp.length(); i++)
            {
                if(fpexp.charAt(i) == '-')
                {
                    negative = true;
                    continue;
                }
                if(fpexp.charAt(i) >= '0' && fpexp.charAt(i) <= '9')
                    sciexp = (sciexp * 10 + fpexp.charAt(i)) - 48;
            }

            if(negative)
                sciexp = -sciexp;
        } else
        {
            fpdecimal = s;
        }
        if(fpdecimal.indexOf("-") != -1)
            sign = -1;
        p = 0;
        int decimalPos = 0;
        do
        {
            if(fpdecimal.charAt(p) >= '1' && fpdecimal.charAt(p) <= '9')
                break;
            if(decimalFound && fpdecimal.charAt(p) == '0')
                decimalPos--;
            if(fpdecimal.charAt(p) == '.')
                decimalFound = true;
        } while(++p != fpdecimal.length());
        int q = 4;
        striped[0] = '0';
        striped[1] = '0';
        striped[2] = '0';
        striped[3] = '0';
        int significantDigits = 0;
        while(p != fpdecimal.length() && q != mant.length * 4 + 4 + 1) 
            if(fpdecimal.charAt(p) == '.')
            {
                decimalFound = true;
                decimalPos = significantDigits;
                p++;
            } else
            if(fpdecimal.charAt(p) < '0' || fpdecimal.charAt(p) > '9')
            {
                p++;
            } else
            {
                striped[q] = fpdecimal.charAt(p);
                q++;
                p++;
                significantDigits++;
            }
        if(decimalFound && q != 4)
            while(--q != 4 && striped[q] == '0') 
                significantDigits--;
        if(decimalFound && significantDigits == 0)
            decimalPos = 0;
        if(!decimalFound)
            decimalPos = q - 4;
        q = 4;
        for(p = (significantDigits - 1) + 4; p > q && striped[p] == '0'; p--);
        int i = (400 - decimalPos - sciexp % 4) % 4;
        q -= i;
        decimalPos += i;
        while(p - q < mant.length * 4) 
        {
            i = 0;
            while(i < 4) 
            {
                striped[++p] = '0';
                i++;
            }
        }
        for(i = mant.length - 1; i >= 0; i--)
        {
            mant[i] = (striped[q] - 48) * 1000 + (striped[q + 1] - 48) * 100 + (striped[q + 2] - 48) * 10 + (striped[q + 3] - 48);
            q += 4;
        }

        exp = (decimalPos + sciexp) / 4;
        if(q < striped.length)
            round((striped[q] - 48) * 1000);
    }

    protected Dfp(DfpField field, byte sign, byte nans)
    {
        this.field = field;
        mant = new int[field.getRadixDigits()];
        this.sign = sign;
        exp = 0;
        this.nans = nans;
    }

    public Dfp newInstance()
    {
        return new Dfp(getField());
    }

    public Dfp newInstance(byte x)
    {
        return new Dfp(getField(), x);
    }

    public Dfp newInstance(int x)
    {
        return new Dfp(getField(), x);
    }

    public Dfp newInstance(long x)
    {
        return new Dfp(getField(), x);
    }

    public Dfp newInstance(double x)
    {
        return new Dfp(getField(), x);
    }

    public Dfp newInstance(Dfp d)
    {
        if(field.getRadixDigits() != d.field.getRadixDigits())
        {
            field.setIEEEFlagsBits(1);
            Dfp result = newInstance(getZero());
            result.nans = 3;
            return dotrap(1, "newInstance", d, result);
        } else
        {
            return new Dfp(d);
        }
    }

    public Dfp newInstance(String s)
    {
        return new Dfp(field, s);
    }

    public Dfp newInstance(byte sig, byte code)
    {
        return field.newDfp(sig, code);
    }

    public DfpField getField()
    {
        return field;
    }

    public int getRadixDigits()
    {
        return field.getRadixDigits();
    }

    public Dfp getZero()
    {
        return field.getZero();
    }

    public Dfp getOne()
    {
        return field.getOne();
    }

    public Dfp getTwo()
    {
        return field.getTwo();
    }

    protected void shiftLeft()
    {
        for(int i = mant.length - 1; i > 0; i--)
            mant[i] = mant[i - 1];

        mant[0] = 0;
        exp--;
    }

    protected void shiftRight()
    {
        for(int i = 0; i < mant.length - 1; i++)
            mant[i] = mant[i + 1];

        mant[mant.length - 1] = 0;
        exp++;
    }

    protected int align(int e)
    {
        int lostdigit = 0;
        boolean inexact = false;
        int diff = exp - e;
        int adiff = diff;
        if(adiff < 0)
            adiff = -adiff;
        if(diff == 0)
            return 0;
        if(adiff > mant.length + 1)
        {
            Arrays.fill(mant, 0);
            exp = e;
            field.setIEEEFlagsBits(16);
            dotrap(16, "align", this, this);
            return 0;
        }
        for(int i = 0; i < adiff; i++)
            if(diff < 0)
            {
                if(lostdigit != 0)
                    inexact = true;
                lostdigit = mant[0];
                shiftRight();
            } else
            {
                shiftLeft();
            }

        if(inexact)
        {
            field.setIEEEFlagsBits(16);
            dotrap(16, "align", this, this);
        }
        return lostdigit;
    }

    public boolean lessThan(Dfp x)
    {
        if(field.getRadixDigits() != x.field.getRadixDigits())
        {
            field.setIEEEFlagsBits(1);
            Dfp result = newInstance(getZero());
            result.nans = 3;
            dotrap(1, "lessThan", x, result);
            return false;
        }
        if(isNaN() || x.isNaN())
        {
            field.setIEEEFlagsBits(1);
            dotrap(1, "lessThan", x, newInstance(getZero()));
            return false;
        } else
        {
            return compare(this, x) < 0;
        }
    }

    public boolean greaterThan(Dfp x)
    {
        if(field.getRadixDigits() != x.field.getRadixDigits())
        {
            field.setIEEEFlagsBits(1);
            Dfp result = newInstance(getZero());
            result.nans = 3;
            dotrap(1, "greaterThan", x, result);
            return false;
        }
        if(isNaN() || x.isNaN())
        {
            field.setIEEEFlagsBits(1);
            dotrap(1, "greaterThan", x, newInstance(getZero()));
            return false;
        } else
        {
            return compare(this, x) > 0;
        }
    }

    public boolean negativeOrNull()
    {
        if(isNaN())
        {
            field.setIEEEFlagsBits(1);
            dotrap(1, "lessThan", this, newInstance(getZero()));
            return false;
        } else
        {
            return sign < 0 || mant[mant.length - 1] == 0 && !isInfinite();
        }
    }

    public boolean strictlyNegative()
    {
        if(isNaN())
        {
            field.setIEEEFlagsBits(1);
            dotrap(1, "lessThan", this, newInstance(getZero()));
            return false;
        } else
        {
            return sign < 0 && (mant[mant.length - 1] != 0 || isInfinite());
        }
    }

    public boolean positiveOrNull()
    {
        if(isNaN())
        {
            field.setIEEEFlagsBits(1);
            dotrap(1, "lessThan", this, newInstance(getZero()));
            return false;
        } else
        {
            return sign > 0 || mant[mant.length - 1] == 0 && !isInfinite();
        }
    }

    public boolean strictlyPositive()
    {
        if(isNaN())
        {
            field.setIEEEFlagsBits(1);
            dotrap(1, "lessThan", this, newInstance(getZero()));
            return false;
        } else
        {
            return sign > 0 && (mant[mant.length - 1] != 0 || isInfinite());
        }
    }

    public Dfp abs()
    {
        Dfp result = newInstance(this);
        result.sign = 1;
        return result;
    }

    public boolean isInfinite()
    {
        return nans == 1;
    }

    public boolean isNaN()
    {
        return nans == 3 || nans == 2;
    }

    public boolean isZero()
    {
        if(isNaN())
        {
            field.setIEEEFlagsBits(1);
            dotrap(1, "lessThan", this, newInstance(getZero()));
            return false;
        } else
        {
            return mant[mant.length - 1] == 0 && !isInfinite();
        }
    }

    public boolean equals(Object other)
    {
        if(other instanceof Dfp)
        {
            Dfp x = (Dfp)other;
            if(isNaN() || x.isNaN() || field.getRadixDigits() != x.field.getRadixDigits())
                return false;
            else
                return compare(this, x) == 0;
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return 17 + (sign << 8) + (nans << 16) + exp + Arrays.hashCode(mant);
    }

    public boolean unequal(Dfp x)
    {
        if(isNaN() || x.isNaN() || field.getRadixDigits() != x.field.getRadixDigits())
            return false;
        else
            return greaterThan(x) || lessThan(x);
    }

    private static int compare(Dfp a, Dfp b)
    {
        if(a.mant[a.mant.length - 1] == 0 && b.mant[b.mant.length - 1] == 0 && a.nans == 0 && b.nans == 0)
            return 0;
        if(a.sign != b.sign)
            return a.sign != -1 ? 1 : -1;
        if(a.nans == 1 && b.nans == 0)
            return a.sign;
        if(a.nans == 0 && b.nans == 1)
            return -b.sign;
        if(a.nans == 1 && b.nans == 1)
            return 0;
        if(b.mant[b.mant.length - 1] != 0 && a.mant[b.mant.length - 1] != 0)
        {
            if(a.exp < b.exp)
                return -a.sign;
            if(a.exp > b.exp)
                return a.sign;
        }
        for(int i = a.mant.length - 1; i >= 0; i--)
        {
            if(a.mant[i] > b.mant[i])
                return a.sign;
            if(a.mant[i] < b.mant[i])
                return -a.sign;
        }

        return 0;
    }

    public Dfp rint()
    {
        return trunc(DfpField.RoundingMode.ROUND_HALF_EVEN);
    }

    public Dfp floor()
    {
        return trunc(DfpField.RoundingMode.ROUND_FLOOR);
    }

    public Dfp ceil()
    {
        return trunc(DfpField.RoundingMode.ROUND_CEIL);
    }

    public Dfp remainder(Dfp d)
    {
        Dfp result = subtract(divide(d).rint().multiply(d));
        if(result.mant[mant.length - 1] == 0)
            result.sign = sign;
        return result;
    }

    protected Dfp trunc(DfpField.RoundingMode rmode)
    {
        boolean changed = false;
        if(isNaN())
            return newInstance(this);
        if(nans == 1)
            return newInstance(this);
        if(mant[mant.length - 1] == 0)
            return newInstance(this);
        Dfp result;
        if(exp < 0)
        {
            field.setIEEEFlagsBits(16);
            result = newInstance(getZero());
            result = dotrap(16, "trunc", this, result);
            return result;
        }
        if(exp >= mant.length)
            return newInstance(this);
        result = newInstance(this);
        for(int i = 0; i < mant.length - result.exp; i++)
        {
            changed |= result.mant[i] != 0;
            result.mant[i] = 0;
        }

        if(changed)
        {
            static class _cls1
            {

                static final int $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[];

                static 
                {
                    $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode = new int[DfpField.RoundingMode.values().length];
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_FLOOR.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_CEIL.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_HALF_EVEN.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_DOWN.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_UP.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_HALF_UP.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_HALF_DOWN.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_HALF_ODD.ordinal()] = 8;
                    }
                    catch(NoSuchFieldError ex) { }
                }
            }

            switch(_cls1..SwitchMap.org.apache.commons.math3.dfp.DfpField.RoundingMode[rmode.ordinal()])
            {
            case 1: // '\001'
                if(result.sign == -1)
                    result = result.add(newInstance(-1));
                break;

            case 2: // '\002'
                if(result.sign == 1)
                    result = result.add(getOne());
                break;

            case 3: // '\003'
            default:
                Dfp half = newInstance("0.5");
                Dfp a = subtract(result);
                a.sign = 1;
                if(a.greaterThan(half))
                {
                    a = newInstance(getOne());
                    a.sign = sign;
                    result = result.add(a);
                }
                if(a.equals(half) && result.exp > 0 && (result.mant[mant.length - result.exp] & 1) != 0)
                {
                    a = newInstance(getOne());
                    a.sign = sign;
                    result = result.add(a);
                }
                break;
            }
            field.setIEEEFlagsBits(16);
            result = dotrap(16, "trunc", this, result);
            return result;
        } else
        {
            return result;
        }
    }

    public int intValue()
    {
        int result = 0;
        Dfp rounded = rint();
        if(rounded.greaterThan(newInstance(0x7fffffff)))
            return 0x7fffffff;
        if(rounded.lessThan(newInstance(0x80000000)))
            return 0x80000000;
        for(int i = mant.length - 1; i >= mant.length - rounded.exp; i--)
            result = result * 10000 + rounded.mant[i];

        if(rounded.sign == -1)
            result = -result;
        return result;
    }

    public int log10K()
    {
        return exp - 1;
    }

    public Dfp power10K(int e)
    {
        Dfp d = newInstance(getOne());
        d.exp = e + 1;
        return d;
    }

    public int intLog10()
    {
        if(mant[mant.length - 1] > 1000)
            return exp * 4 - 1;
        if(mant[mant.length - 1] > 100)
            return exp * 4 - 2;
        if(mant[mant.length - 1] > 10)
            return exp * 4 - 3;
        else
            return exp * 4 - 4;
    }

    public Dfp power10(int e)
    {
        Dfp d = newInstance(getOne());
        if(e >= 0)
            d.exp = e / 4 + 1;
        else
            d.exp = (e + 1) / 4;
        switch((e % 4 + 4) % 4)
        {
        case 1: // '\001'
            d = d.multiply(10);
            break;

        case 2: // '\002'
            d = d.multiply(100);
            break;

        default:
            d = d.multiply(1000);
            break;

        case 0: // '\0'
            break;
        }
        return d;
    }

    protected int complement(int extra)
    {
        extra = 10000 - extra;
        for(int i = 0; i < mant.length; i++)
            mant[i] = 10000 - mant[i] - 1;

        int rh = extra / 10000;
        extra -= rh * 10000;
        for(int i = 0; i < mant.length; i++)
        {
            int r = mant[i] + rh;
            rh = r / 10000;
            mant[i] = r - rh * 10000;
        }

        return extra;
    }

    public Dfp add(Dfp x)
    {
        if(field.getRadixDigits() != x.field.getRadixDigits())
        {
            field.setIEEEFlagsBits(1);
            Dfp result = newInstance(getZero());
            result.nans = 3;
            return dotrap(1, "add", x, result);
        }
        if(nans != 0 || x.nans != 0)
        {
            if(isNaN())
                return this;
            if(x.isNaN())
                return x;
            if(nans == 1 && x.nans == 0)
                return this;
            if(x.nans == 1 && nans == 0)
                return x;
            if(x.nans == 1 && nans == 1 && sign == x.sign)
                return x;
            if(x.nans == 1 && nans == 1 && sign != x.sign)
            {
                field.setIEEEFlagsBits(1);
                Dfp result = newInstance(getZero());
                result.nans = 3;
                result = dotrap(1, "add", x, result);
                return result;
            }
        }
        Dfp a = newInstance(this);
        Dfp b = newInstance(x);
        Dfp result = newInstance(getZero());
        byte asign = a.sign;
        byte bsign = b.sign;
        a.sign = 1;
        b.sign = 1;
        byte rsign = bsign;
        if(compare(a, b) > 0)
            rsign = asign;
        if(b.mant[mant.length - 1] == 0)
            b.exp = a.exp;
        if(a.mant[mant.length - 1] == 0)
            a.exp = b.exp;
        int aextradigit = 0;
        int bextradigit = 0;
        if(a.exp < b.exp)
            aextradigit = a.align(b.exp);
        else
            bextradigit = b.align(a.exp);
        if(asign != bsign)
            if(asign == rsign)
                bextradigit = b.complement(bextradigit);
            else
                aextradigit = a.complement(aextradigit);
        int rh = 0;
        for(int i = 0; i < mant.length; i++)
        {
            int r = a.mant[i] + b.mant[i] + rh;
            rh = r / 10000;
            result.mant[i] = r - rh * 10000;
        }

        result.exp = a.exp;
        result.sign = rsign;
        if(rh != 0 && asign == bsign)
        {
            int lostdigit = result.mant[0];
            result.shiftRight();
            result.mant[mant.length - 1] = rh;
            int excp = result.round(lostdigit);
            if(excp != 0)
                result = dotrap(excp, "add", x, result);
        }
        for(int i = 0; i < mant.length && result.mant[mant.length - 1] == 0; i++)
        {
            result.shiftLeft();
            if(i == 0)
            {
                result.mant[0] = aextradigit + bextradigit;
                aextradigit = 0;
                bextradigit = 0;
            }
        }

        if(result.mant[mant.length - 1] == 0)
        {
            result.exp = 0;
            if(asign != bsign)
                result.sign = 1;
        }
        int excp = result.round(aextradigit + bextradigit);
        if(excp != 0)
            result = dotrap(excp, "add", x, result);
        return result;
    }

    public Dfp negate()
    {
        Dfp result = newInstance(this);
        result.sign = (byte)(-result.sign);
        return result;
    }

    public Dfp subtract(Dfp x)
    {
        return add(x.negate());
    }

    protected int round(int n)
    {
        boolean inc = false;
        switch(_cls1..SwitchMap.org.apache.commons.math3.dfp.DfpField.RoundingMode[field.getRoundingMode().ordinal()])
        {
        case 4: // '\004'
            inc = false;
            break;

        case 5: // '\005'
            inc = n != 0;
            break;

        case 6: // '\006'
            inc = n >= 5000;
            break;

        case 7: // '\007'
            inc = n > 5000;
            break;

        case 3: // '\003'
            inc = n > 5000 || n == 5000 && (mant[0] & 1) == 1;
            break;

        case 8: // '\b'
            inc = n > 5000 || n == 5000 && (mant[0] & 1) == 0;
            break;

        case 2: // '\002'
            inc = sign == 1 && n != 0;
            break;

        case 1: // '\001'
        default:
            inc = sign == -1 && n != 0;
            break;
        }
        if(inc)
        {
            int rh = 1;
            for(int i = 0; i < mant.length; i++)
            {
                int r = mant[i] + rh;
                rh = r / 10000;
                mant[i] = r - rh * 10000;
            }

            if(rh != 0)
            {
                shiftRight();
                mant[mant.length - 1] = rh;
            }
        }
        if(exp < -32767)
        {
            field.setIEEEFlagsBits(8);
            return 8;
        }
        if(exp > 32768)
        {
            field.setIEEEFlagsBits(4);
            return 4;
        }
        if(n != 0)
        {
            field.setIEEEFlagsBits(16);
            return 16;
        } else
        {
            return 0;
        }
    }

    public Dfp multiply(Dfp x)
    {
        Dfp result;
        if(field.getRadixDigits() != x.field.getRadixDigits())
        {
            field.setIEEEFlagsBits(1);
            result = newInstance(getZero());
            result.nans = 3;
            return dotrap(1, "multiply", x, result);
        }
        result = newInstance(getZero());
        if(nans != 0 || x.nans != 0)
        {
            if(isNaN())
                return this;
            if(x.isNaN())
                return x;
            if(nans == 1 && x.nans == 0 && x.mant[mant.length - 1] != 0)
            {
                result = newInstance(this);
                result.sign = (byte)(sign * x.sign);
                return result;
            }
            if(x.nans == 1 && nans == 0 && mant[mant.length - 1] != 0)
            {
                result = newInstance(x);
                result.sign = (byte)(sign * x.sign);
                return result;
            }
            if(x.nans == 1 && nans == 1)
            {
                result = newInstance(this);
                result.sign = (byte)(sign * x.sign);
                return result;
            }
            if(x.nans == 1 && nans == 0 && mant[mant.length - 1] == 0 || nans == 1 && x.nans == 0 && x.mant[mant.length - 1] == 0)
            {
                field.setIEEEFlagsBits(1);
                result = newInstance(getZero());
                result.nans = 3;
                result = dotrap(1, "multiply", x, result);
                return result;
            }
        }
        int product[] = new int[mant.length * 2];
        for(int i = 0; i < mant.length; i++)
        {
            int rh = 0;
            for(int j = 0; j < mant.length; j++)
            {
                int r = mant[i] * x.mant[j];
                r += product[i + j] + rh;
                rh = r / 10000;
                product[i + j] = r - rh * 10000;
            }

            product[i + mant.length] = rh;
        }

        int md = mant.length * 2 - 1;
        int i = mant.length * 2 - 1;
        do
        {
            if(i < 0)
                break;
            if(product[i] != 0)
            {
                md = i;
                break;
            }
            i--;
        } while(true);
        for(i = 0; i < mant.length; i++)
            result.mant[mant.length - i - 1] = product[md - i];

        result.exp = ((exp + x.exp + md) - 2 * mant.length) + 1;
        result.sign = (byte)(sign != x.sign ? -1 : 1);
        if(result.mant[mant.length - 1] == 0)
            result.exp = 0;
        int excp;
        if(md > mant.length - 1)
            excp = result.round(product[md - mant.length]);
        else
            excp = result.round(0);
        if(excp != 0)
            result = dotrap(excp, "multiply", x, result);
        return result;
    }

    public Dfp multiply(int x)
    {
        if(x >= 0 && x < 10000)
            return multiplyFast(x);
        else
            return multiply(newInstance(x));
    }

    private Dfp multiplyFast(int x)
    {
        Dfp result = newInstance(this);
        if(nans != 0)
        {
            if(isNaN())
                return this;
            if(nans == 1 && x != 0)
            {
                result = newInstance(this);
                return result;
            }
            if(nans == 1 && x == 0)
            {
                field.setIEEEFlagsBits(1);
                result = newInstance(getZero());
                result.nans = 3;
                result = dotrap(1, "multiply", newInstance(getZero()), result);
                return result;
            }
        }
        if(x < 0 || x >= 10000)
        {
            field.setIEEEFlagsBits(1);
            result = newInstance(getZero());
            result.nans = 3;
            result = dotrap(1, "multiply", result, result);
            return result;
        }
        int rh = 0;
        for(int i = 0; i < mant.length; i++)
        {
            int r = mant[i] * x + rh;
            rh = r / 10000;
            result.mant[i] = r - rh * 10000;
        }

        int lostdigit = 0;
        if(rh != 0)
        {
            lostdigit = result.mant[0];
            result.shiftRight();
            result.mant[mant.length - 1] = rh;
        }
        if(result.mant[mant.length - 1] == 0)
            result.exp = 0;
        int excp = result.round(lostdigit);
        if(excp != 0)
            result = dotrap(excp, "multiply", result, result);
        return result;
    }

    public Dfp divide(Dfp divisor)
    {
        int trial = 0;
        int md = 0;
        Dfp result;
        if(field.getRadixDigits() != divisor.field.getRadixDigits())
        {
            field.setIEEEFlagsBits(1);
            result = newInstance(getZero());
            result.nans = 3;
            return dotrap(1, "divide", divisor, result);
        }
        result = newInstance(getZero());
        if(nans != 0 || divisor.nans != 0)
        {
            if(isNaN())
                return this;
            if(divisor.isNaN())
                return divisor;
            if(nans == 1 && divisor.nans == 0)
            {
                result = newInstance(this);
                result.sign = (byte)(sign * divisor.sign);
                return result;
            }
            if(divisor.nans == 1 && nans == 0)
            {
                result = newInstance(getZero());
                result.sign = (byte)(sign * divisor.sign);
                return result;
            }
            if(divisor.nans == 1 && nans == 1)
            {
                field.setIEEEFlagsBits(1);
                result = newInstance(getZero());
                result.nans = 3;
                result = dotrap(1, "divide", divisor, result);
                return result;
            }
        }
        if(divisor.mant[mant.length - 1] == 0)
        {
            field.setIEEEFlagsBits(2);
            result = newInstance(getZero());
            result.sign = (byte)(sign * divisor.sign);
            result.nans = 1;
            result = dotrap(2, "divide", divisor, result);
            return result;
        }
        int dividend[] = new int[mant.length + 1];
        int quotient[] = new int[mant.length + 2];
        int remainder[] = new int[mant.length + 1];
        dividend[mant.length] = 0;
        quotient[mant.length] = 0;
        quotient[mant.length + 1] = 0;
        remainder[mant.length] = 0;
        int i;
        for(i = 0; i < mant.length; i++)
        {
            dividend[i] = mant[i];
            quotient[i] = 0;
            remainder[i] = 0;
        }

        int nsqd = 0;
        int qd = mant.length + 1;
        do
        {
            if(qd < 0)
                break;
            int divMsb = dividend[mant.length] * 10000 + dividend[mant.length - 1];
            int min = divMsb / (divisor.mant[mant.length - 1] + 1);
            int max = (divMsb + 1) / divisor.mant[mant.length - 1];
            boolean trialgood = false;
            do
            {
                if(trialgood)
                    break;
                trial = (min + max) / 2;
                int rh = 0;
                for(int i = 0; i < mant.length + 1; i++)
                {
                    int dm = i >= mant.length ? 0 : divisor.mant[i];
                    int r = dm * trial + rh;
                    rh = r / 10000;
                    remainder[i] = r - rh * 10000;
                }

                rh = 1;
                for(int i = 0; i < mant.length + 1; i++)
                {
                    int r = (9999 - remainder[i]) + dividend[i] + rh;
                    rh = r / 10000;
                    remainder[i] = r - rh * 10000;
                }

                if(rh == 0)
                {
                    max = trial - 1;
                } else
                {
                    int minadj = remainder[mant.length] * 10000 + remainder[mant.length - 1];
                    minadj /= divisor.mant[mant.length - 1] + 1;
                    if(minadj >= 2)
                    {
                        min = trial + minadj;
                    } else
                    {
                        trialgood = false;
                        int i = mant.length - 1;
                        do
                        {
                            if(i < 0)
                                break;
                            if(divisor.mant[i] > remainder[i])
                                trialgood = true;
                            if(divisor.mant[i] < remainder[i])
                                break;
                            i--;
                        } while(true);
                        if(remainder[mant.length] != 0)
                            trialgood = false;
                        if(!trialgood)
                            min = trial + 1;
                    }
                }
            } while(true);
            quotient[qd] = trial;
            if(trial != 0 || nsqd != 0)
                nsqd++;
            if(field.getRoundingMode() == DfpField.RoundingMode.ROUND_DOWN && nsqd == mant.length || nsqd > mant.length)
                break;
            dividend[0] = 0;
            for(int i = 0; i < mant.length; i++)
                dividend[i + 1] = remainder[i];

            qd--;
        } while(true);
        md = mant.length;
        divMsb = mant.length + 1;
        do
        {
            if(divMsb < 0)
                break;
            if(quotient[divMsb] != 0)
            {
                md = divMsb;
                break;
            }
            divMsb--;
        } while(true);
        for(divMsb = 0; divMsb < mant.length; divMsb++)
            result.mant[mant.length - divMsb - 1] = quotient[md - divMsb];

        result.exp = ((exp - divisor.exp) + md) - mant.length;
        result.sign = (byte)(sign != divisor.sign ? -1 : 1);
        if(result.mant[mant.length - 1] == 0)
            result.exp = 0;
        int excp;
        if(md > mant.length - 1)
            excp = result.round(quotient[md - mant.length]);
        else
            excp = result.round(0);
        if(excp != 0)
            result = dotrap(excp, "divide", divisor, result);
        return result;
    }

    public Dfp divide(int divisor)
    {
        if(nans != 0)
        {
            if(isNaN())
                return this;
            if(nans == 1)
                return newInstance(this);
        }
        Dfp result;
        if(divisor == 0)
        {
            field.setIEEEFlagsBits(2);
            result = newInstance(getZero());
            result.sign = sign;
            result.nans = 1;
            result = dotrap(2, "divide", getZero(), result);
            return result;
        }
        if(divisor < 0 || divisor >= 10000)
        {
            field.setIEEEFlagsBits(1);
            result = newInstance(getZero());
            result.nans = 3;
            result = dotrap(1, "divide", result, result);
            return result;
        }
        result = newInstance(this);
        int rl = 0;
        for(int i = mant.length - 1; i >= 0; i--)
        {
            int r = rl * 10000 + result.mant[i];
            int rh = r / divisor;
            rl = r - rh * divisor;
            result.mant[i] = rh;
        }

        if(result.mant[mant.length - 1] == 0)
        {
            result.shiftLeft();
            int r = rl * 10000;
            int rh = r / divisor;
            rl = r - rh * divisor;
            result.mant[0] = rh;
        }
        int excp = result.round((rl * 10000) / divisor);
        if(excp != 0)
            result = dotrap(excp, "divide", result, result);
        return result;
    }

    public Dfp reciprocal()
    {
        return field.getOne().divide(this);
    }

    public Dfp sqrt()
    {
        if(nans == 0 && mant[mant.length - 1] == 0)
            return newInstance(this);
        if(nans != 0)
        {
            if(nans == 1 && sign == 1)
                return newInstance(this);
            if(nans == 3)
                return newInstance(this);
            if(nans == 2)
            {
                field.setIEEEFlagsBits(1);
                Dfp result = newInstance(this);
                result = dotrap(1, "sqrt", null, result);
                return result;
            }
        }
        if(sign == -1)
        {
            field.setIEEEFlagsBits(1);
            Dfp result = newInstance(this);
            result.nans = 3;
            result = dotrap(1, "sqrt", null, result);
            return result;
        }
        Dfp x = newInstance(this);
        if(x.exp < -1 || x.exp > 1)
            x.exp = exp / 2;
        switch(x.mant[mant.length - 1] / 2000)
        {
        case 0: // '\0'
            x.mant[mant.length - 1] = x.mant[mant.length - 1] / 2 + 1;
            break;

        case 2: // '\002'
            x.mant[mant.length - 1] = 1500;
            break;

        case 3: // '\003'
            x.mant[mant.length - 1] = 2200;
            break;

        case 1: // '\001'
        default:
            x.mant[mant.length - 1] = 3000;
            break;
        }
        Dfp dx = newInstance(x);
        Dfp px = getZero();
        Dfp ppx = getZero();
        do
        {
            if(!x.unequal(px))
                break;
            dx = newInstance(x);
            dx.sign = -1;
            dx = dx.add(divide(x));
            dx = dx.divide(2);
            ppx = px;
            px = x;
            x = x.add(dx);
        } while(!x.equals(ppx) && dx.mant[mant.length - 1] != 0);
        return x;
    }

    public String toString()
    {
        if(nans != 0)
            if(nans == 1)
                return sign >= 0 ? "Infinity" : "-Infinity";
            else
                return "NaN";
        if(exp > mant.length || exp < -1)
            return dfp2sci();
        else
            return dfp2string();
    }

    protected String dfp2sci()
    {
        char rawdigits[] = new char[mant.length * 4];
        char outputbuffer[] = new char[mant.length * 4 + 20];
        int p = 0;
        for(int i = mant.length - 1; i >= 0; i--)
        {
            rawdigits[p++] = (char)(mant[i] / 1000 + 48);
            rawdigits[p++] = (char)((mant[i] / 100) % 10 + 48);
            rawdigits[p++] = (char)((mant[i] / 10) % 10 + 48);
            rawdigits[p++] = (char)(mant[i] % 10 + 48);
        }

        for(p = 0; p < rawdigits.length && rawdigits[p] == '0'; p++);
        int shf = p;
        int q = 0;
        if(sign == -1)
            outputbuffer[q++] = '-';
        if(p != rawdigits.length)
        {
            outputbuffer[q++] = rawdigits[p++];
            for(outputbuffer[q++] = '.'; p < rawdigits.length; outputbuffer[q++] = rawdigits[p++]);
        } else
        {
            outputbuffer[q++] = '0';
            outputbuffer[q++] = '.';
            outputbuffer[q++] = '0';
            outputbuffer[q++] = 'e';
            outputbuffer[q++] = '0';
            return new String(outputbuffer, 0, 5);
        }
        outputbuffer[q++] = 'e';
        int e = exp * 4 - shf - 1;
        int ae = e;
        if(e < 0)
            ae = -e;
        for(p = 0x3b9aca00; p > ae; p /= 10);
        if(e < 0)
            outputbuffer[q++] = '-';
        for(; p > 0; p /= 10)
        {
            outputbuffer[q++] = (char)(ae / p + 48);
            ae %= p;
        }

        return new String(outputbuffer, 0, q);
    }

    protected String dfp2string()
    {
        char buffer[] = new char[mant.length * 4 + 20];
        int p = 1;
        int e = exp;
        boolean pointInserted = false;
        buffer[0] = ' ';
        if(e <= 0)
        {
            buffer[p++] = '0';
            buffer[p++] = '.';
            pointInserted = true;
        }
        for(; e < 0; e++)
        {
            buffer[p++] = '0';
            buffer[p++] = '0';
            buffer[p++] = '0';
            buffer[p++] = '0';
        }

        for(int i = mant.length - 1; i >= 0; i--)
        {
            buffer[p++] = (char)(mant[i] / 1000 + 48);
            buffer[p++] = (char)((mant[i] / 100) % 10 + 48);
            buffer[p++] = (char)((mant[i] / 10) % 10 + 48);
            buffer[p++] = (char)(mant[i] % 10 + 48);
            if(--e == 0)
            {
                buffer[p++] = '.';
                pointInserted = true;
            }
        }

        for(; e > 0; e--)
        {
            buffer[p++] = '0';
            buffer[p++] = '0';
            buffer[p++] = '0';
            buffer[p++] = '0';
        }

        if(!pointInserted)
            buffer[p++] = '.';
        int q;
        for(q = 1; buffer[q] == '0'; q++);
        if(buffer[q] == '.')
            q--;
        for(; buffer[p - 1] == '0'; p--);
        if(sign < 0)
            buffer[--q] = '-';
        return new String(buffer, q, p - q);
    }

    public Dfp dotrap(int type, String what, Dfp oper, Dfp result)
    {
        Dfp def = result;
        switch(type)
        {
        case 1: // '\001'
            def = newInstance(getZero());
            def.sign = result.sign;
            def.nans = 3;
            break;

        case 2: // '\002'
            if(nans == 0 && mant[mant.length - 1] != 0)
            {
                def = newInstance(getZero());
                def.sign = (byte)(sign * oper.sign);
                def.nans = 1;
            }
            if(nans == 0 && mant[mant.length - 1] == 0)
            {
                def = newInstance(getZero());
                def.nans = 3;
            }
            if(nans == 1 || nans == 3)
            {
                def = newInstance(getZero());
                def.nans = 3;
            }
            if(nans == 1 || nans == 2)
            {
                def = newInstance(getZero());
                def.nans = 3;
            }
            break;

        case 8: // '\b'
            if(result.exp + mant.length < -32767)
            {
                def = newInstance(getZero());
                def.sign = result.sign;
            } else
            {
                def = newInstance(result);
            }
            result.exp += 32760;
            break;

        case 4: // '\004'
            result.exp -= 32760;
            def = newInstance(getZero());
            def.sign = result.sign;
            def.nans = 1;
            break;

        case 3: // '\003'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        default:
            def = result;
            break;
        }
        return trap(type, what, oper, def, result);
    }

    protected Dfp trap(int type, String what, Dfp oper, Dfp def, Dfp result)
    {
        return def;
    }

    public int classify()
    {
        return nans;
    }

    public static Dfp copysign(Dfp x, Dfp y)
    {
        Dfp result = x.newInstance(x);
        result.sign = y.sign;
        return result;
    }

    public Dfp nextAfter(Dfp x)
    {
        if(field.getRadixDigits() != x.field.getRadixDigits())
        {
            field.setIEEEFlagsBits(1);
            Dfp result = newInstance(getZero());
            result.nans = 3;
            return dotrap(1, "nextAfter", x, result);
        }
        boolean up = false;
        if(lessThan(x))
            up = true;
        if(compare(this, x) == 0)
            return newInstance(x);
        if(lessThan(getZero()))
            up = !up;
        Dfp result;
        if(up)
        {
            Dfp inc = newInstance(getOne());
            inc.exp = (exp - mant.length) + 1;
            inc.sign = sign;
            if(equals(getZero()))
                inc.exp = -32767 - mant.length;
            result = add(inc);
        } else
        {
            Dfp inc = newInstance(getOne());
            inc.exp = exp;
            inc.sign = sign;
            if(equals(inc))
                inc.exp = exp - mant.length;
            else
                inc.exp = (exp - mant.length) + 1;
            if(equals(getZero()))
                inc.exp = -32767 - mant.length;
            result = subtract(inc);
        }
        if(result.classify() == 1 && classify() != 1)
        {
            field.setIEEEFlagsBits(16);
            result = dotrap(16, "nextAfter", x, result);
        }
        if(result.equals(getZero()) && !equals(getZero()))
        {
            field.setIEEEFlagsBits(16);
            result = dotrap(16, "nextAfter", x, result);
        }
        return result;
    }

    public double toDouble()
    {
        if(isInfinite())
            return !lessThan(getZero()) ? (1.0D / 0.0D) : (-1.0D / 0.0D);
        if(isNaN())
            return (0.0D / 0.0D);
        Dfp y = this;
        boolean negate = false;
        int cmp0 = compare(this, getZero());
        if(cmp0 == 0)
            return sign >= 0 ? 0.0D : -0D;
        if(cmp0 < 0)
        {
            y = negate();
            negate = true;
        }
        int exponent = (int)((double)y.intLog10() * 3.3199999999999998D);
        if(exponent < 0)
            exponent--;
        for(Dfp tempDfp = DfpMath.pow(getTwo(), exponent); tempDfp.lessThan(y) || tempDfp.equals(y);)
        {
            tempDfp = tempDfp.multiply(2);
            exponent++;
        }

        exponent--;
        y = y.divide(DfpMath.pow(getTwo(), exponent));
        if(exponent > -1023)
            y = y.subtract(getOne());
        if(exponent < -1074)
            return 0.0D;
        if(exponent > 1023)
            return negate ? (-1.0D / 0.0D) : (1.0D / 0.0D);
        y = y.multiply(newInstance(0x10000000000000L)).rint();
        String str = y.toString();
        str = str.substring(0, str.length() - 1);
        long mantissa = Long.parseLong(str);
        if(mantissa == 0x10000000000000L)
        {
            mantissa = 0L;
            exponent++;
        }
        if(exponent <= -1023)
            exponent--;
        while(exponent < -1023) 
        {
            exponent++;
            mantissa >>>= 1;
        }
        long bits = mantissa | (long)exponent + 1023L << 52;
        double x = Double.longBitsToDouble(bits);
        if(negate)
            x = -x;
        return x;
    }

    public double[] toSplitDouble()
    {
        double split[] = new double[2];
        long mask = 0xffffffffc0000000L;
        split[0] = Double.longBitsToDouble(Double.doubleToLongBits(toDouble()) & mask);
        split[1] = subtract(newInstance(split[0])).toDouble();
        return split;
    }

    public double getReal()
    {
        return toDouble();
    }

    public Dfp add(double a)
    {
        return add(newInstance(a));
    }

    public Dfp subtract(double a)
    {
        return subtract(newInstance(a));
    }

    public Dfp multiply(double a)
    {
        return multiply(newInstance(a));
    }

    public Dfp divide(double a)
    {
        return divide(newInstance(a));
    }

    public Dfp remainder(double a)
    {
        return remainder(newInstance(a));
    }

    public long round()
    {
        return FastMath.round(toDouble());
    }

    public Dfp signum()
    {
        if(isNaN() || isZero())
            return this;
        else
            return newInstance(sign <= 0 ? -1 : 1);
    }

    public Dfp copySign(Dfp s)
    {
        if(sign >= 0 && s.sign >= 0 || sign < 0 && s.sign < 0)
            return this;
        else
            return negate();
    }

    public Dfp copySign(double s)
    {
        long sb = Double.doubleToLongBits(s);
        if(sign >= 0 && sb >= 0L || sign < 0 && sb < 0L)
            return this;
        else
            return negate();
    }

    public Dfp scalb(int n)
    {
        return multiply(DfpMath.pow(getTwo(), n));
    }

    public Dfp hypot(Dfp y)
    {
        return multiply(this).add(y.multiply(y)).sqrt();
    }

    public Dfp cbrt()
    {
        return rootN(3);
    }

    public Dfp rootN(int n)
    {
        return sign < 0 ? DfpMath.pow(negate(), getOne().divide(n)).negate() : DfpMath.pow(this, getOne().divide(n));
    }

    public Dfp pow(double p)
    {
        return DfpMath.pow(this, newInstance(p));
    }

    public Dfp pow(int n)
    {
        return DfpMath.pow(this, n);
    }

    public Dfp pow(Dfp e)
    {
        return DfpMath.pow(this, e);
    }

    public Dfp exp()
    {
        return DfpMath.exp(this);
    }

    public Dfp expm1()
    {
        return DfpMath.exp(this).subtract(getOne());
    }

    public Dfp log()
    {
        return DfpMath.log(this);
    }

    public Dfp log1p()
    {
        return DfpMath.log(add(getOne()));
    }

    /**
     * @deprecated Method log10 is deprecated
     */

    public int log10()
    {
        return intLog10();
    }

    public Dfp cos()
    {
        return DfpMath.cos(this);
    }

    public Dfp sin()
    {
        return DfpMath.sin(this);
    }

    public Dfp tan()
    {
        return DfpMath.tan(this);
    }

    public Dfp acos()
    {
        return DfpMath.acos(this);
    }

    public Dfp asin()
    {
        return DfpMath.asin(this);
    }

    public Dfp atan()
    {
        return DfpMath.atan(this);
    }

    public Dfp atan2(Dfp x)
        throws DimensionMismatchException
    {
        Dfp r = x.multiply(x).add(multiply(this)).sqrt();
        if(x.sign >= 0)
        {
            return getTwo().multiply(divide(r.add(x)).atan());
        } else
        {
            Dfp tmp = getTwo().multiply(divide(r.subtract(x)).atan());
            Dfp pmPi = newInstance(tmp.sign > 0 ? 3.1415926535897931D : -3.1415926535897931D);
            return pmPi.subtract(tmp);
        }
    }

    public Dfp cosh()
    {
        return DfpMath.exp(this).add(DfpMath.exp(negate())).divide(2);
    }

    public Dfp sinh()
    {
        return DfpMath.exp(this).subtract(DfpMath.exp(negate())).divide(2);
    }

    public Dfp tanh()
    {
        Dfp ePlus = DfpMath.exp(this);
        Dfp eMinus = DfpMath.exp(negate());
        return ePlus.subtract(eMinus).divide(ePlus.add(eMinus));
    }

    public Dfp acosh()
    {
        return multiply(this).subtract(getOne()).sqrt().add(this).log();
    }

    public Dfp asinh()
    {
        return multiply(this).add(getOne()).sqrt().add(this).log();
    }

    public Dfp atanh()
    {
        return getOne().add(this).divide(getOne().subtract(this)).log().divide(2);
    }

    public Dfp linearCombination(Dfp a[], Dfp b[])
        throws DimensionMismatchException
    {
        if(a.length != b.length)
            throw new DimensionMismatchException(a.length, b.length);
        Dfp r = getZero();
        for(int i = 0; i < a.length; i++)
            r = r.add(a[i].multiply(b[i]));

        return r;
    }

    public Dfp linearCombination(double a[], Dfp b[])
        throws DimensionMismatchException
    {
        if(a.length != b.length)
            throw new DimensionMismatchException(a.length, b.length);
        Dfp r = getZero();
        for(int i = 0; i < a.length; i++)
            r = r.add(b[i].multiply(a[i]));

        return r;
    }

    public Dfp linearCombination(Dfp a1, Dfp b1, Dfp a2, Dfp b2)
    {
        return a1.multiply(b1).add(a2.multiply(b2));
    }

    public Dfp linearCombination(double a1, Dfp b1, double a2, Dfp b2)
    {
        return b1.multiply(a1).add(b2.multiply(a2));
    }

    public Dfp linearCombination(Dfp a1, Dfp b1, Dfp a2, Dfp b2, Dfp a3, Dfp b3)
    {
        return a1.multiply(b1).add(a2.multiply(b2)).add(a3.multiply(b3));
    }

    public Dfp linearCombination(double a1, Dfp b1, double a2, Dfp b2, double a3, Dfp b3)
    {
        return b1.multiply(a1).add(b2.multiply(a2)).add(b3.multiply(a3));
    }

    public Dfp linearCombination(Dfp a1, Dfp b1, Dfp a2, Dfp b2, Dfp a3, Dfp b3, Dfp a4, 
            Dfp b4)
    {
        return a1.multiply(b1).add(a2.multiply(b2)).add(a3.multiply(b3)).add(a4.multiply(b4));
    }

    public Dfp linearCombination(double a1, Dfp b1, double a2, Dfp b2, double a3, Dfp b3, double a4, Dfp b4)
    {
        return b1.multiply(a1).add(b2.multiply(a2)).add(b3.multiply(a3)).add(b4.multiply(a4));
    }

    public volatile Object linearCombination(double x0, Object x1, double x2, Object x3, double x4, Object x5, double x6, Object x7)
    {
        return linearCombination(x0, (Dfp)x1, x2, (Dfp)x3, x4, (Dfp)x5, x6, (Dfp)x7);
    }

    public volatile Object linearCombination(Object x0, Object x1, Object x2, Object x3, Object x4, Object x5, Object x6, 
            Object x7)
    {
        return linearCombination((Dfp)x0, (Dfp)x1, (Dfp)x2, (Dfp)x3, (Dfp)x4, (Dfp)x5, (Dfp)x6, (Dfp)x7);
    }

    public volatile Object linearCombination(double x0, Object x1, double x2, Object x3, double x4, Object x5)
    {
        return linearCombination(x0, (Dfp)x1, x2, (Dfp)x3, x4, (Dfp)x5);
    }

    public volatile Object linearCombination(Object x0, Object x1, Object x2, Object x3, Object x4, Object x5)
    {
        return linearCombination((Dfp)x0, (Dfp)x1, (Dfp)x2, (Dfp)x3, (Dfp)x4, (Dfp)x5);
    }

    public volatile Object linearCombination(double x0, Object x1, double x2, Object x3)
    {
        return linearCombination(x0, (Dfp)x1, x2, (Dfp)x3);
    }

    public volatile Object linearCombination(Object x0, Object x1, Object x2, Object x3)
    {
        return linearCombination((Dfp)x0, (Dfp)x1, (Dfp)x2, (Dfp)x3);
    }

    public volatile Object linearCombination(double x0[], Object x1[])
        throws DimensionMismatchException
    {
        return linearCombination(x0, (Dfp[])x1);
    }

    public volatile Object linearCombination(Object x0[], Object x1[])
        throws DimensionMismatchException
    {
        return linearCombination((Dfp[])x0, (Dfp[])x1);
    }

    public volatile Object atanh()
    {
        return atanh();
    }

    public volatile Object asinh()
    {
        return asinh();
    }

    public volatile Object acosh()
    {
        return acosh();
    }

    public volatile Object tanh()
    {
        return tanh();
    }

    public volatile Object sinh()
    {
        return sinh();
    }

    public volatile Object cosh()
    {
        return cosh();
    }

    public volatile Object atan2(Object x0)
        throws DimensionMismatchException
    {
        return atan2((Dfp)x0);
    }

    public volatile Object atan()
    {
        return atan();
    }

    public volatile Object asin()
    {
        return asin();
    }

    public volatile Object acos()
    {
        return acos();
    }

    public volatile Object tan()
    {
        return tan();
    }

    public volatile Object sin()
    {
        return sin();
    }

    public volatile Object cos()
    {
        return cos();
    }

    public volatile Object log1p()
    {
        return log1p();
    }

    public volatile Object log()
    {
        return log();
    }

    public volatile Object expm1()
    {
        return expm1();
    }

    public volatile Object exp()
    {
        return exp();
    }

    public volatile Object pow(Object x0)
        throws DimensionMismatchException
    {
        return pow((Dfp)x0);
    }

    public volatile Object pow(int x0)
    {
        return pow(x0);
    }

    public volatile Object pow(double x0)
    {
        return pow(x0);
    }

    public volatile Object rootN(int x0)
    {
        return rootN(x0);
    }

    public volatile Object cbrt()
    {
        return cbrt();
    }

    public volatile Object sqrt()
    {
        return sqrt();
    }

    public volatile Object reciprocal()
    {
        return reciprocal();
    }

    public volatile Object hypot(Object x0)
        throws DimensionMismatchException
    {
        return hypot((Dfp)x0);
    }

    public volatile Object scalb(int x0)
    {
        return scalb(x0);
    }

    public volatile Object copySign(double x0)
    {
        return copySign(x0);
    }

    public volatile Object copySign(Object x0)
    {
        return copySign((Dfp)x0);
    }

    public volatile Object signum()
    {
        return signum();
    }

    public volatile Object rint()
    {
        return rint();
    }

    public volatile Object floor()
    {
        return floor();
    }

    public volatile Object ceil()
    {
        return ceil();
    }

    public volatile Object abs()
    {
        return abs();
    }

    public volatile Object remainder(Object x0)
        throws DimensionMismatchException
    {
        return remainder((Dfp)x0);
    }

    public volatile Object remainder(double x0)
    {
        return remainder(x0);
    }

    public volatile Object divide(double x0)
    {
        return divide(x0);
    }

    public volatile Object multiply(double x0)
    {
        return multiply(x0);
    }

    public volatile Object subtract(double x0)
    {
        return subtract(x0);
    }

    public volatile Object add(double x0)
    {
        return add(x0);
    }

    public volatile Field getField()
    {
        return getField();
    }

    public volatile Object divide(Object x0)
        throws NullArgumentException, MathArithmeticException
    {
        return divide((Dfp)x0);
    }

    public volatile Object multiply(Object x0)
        throws NullArgumentException
    {
        return multiply((Dfp)x0);
    }

    public volatile Object multiply(int x0)
    {
        return multiply(x0);
    }

    public volatile Object negate()
    {
        return negate();
    }

    public volatile Object subtract(Object x0)
        throws NullArgumentException
    {
        return subtract((Dfp)x0);
    }

    public volatile Object add(Object x0)
        throws NullArgumentException
    {
        return add((Dfp)x0);
    }

    public static final int RADIX = 10000;
    public static final int MIN_EXP = -32767;
    public static final int MAX_EXP = 32768;
    public static final int ERR_SCALE = 32760;
    public static final byte FINITE = 0;
    public static final byte INFINITE = 1;
    public static final byte SNAN = 2;
    public static final byte QNAN = 3;
    private static final String NAN_STRING = "NaN";
    private static final String POS_INFINITY_STRING = "Infinity";
    private static final String NEG_INFINITY_STRING = "-Infinity";
    private static final String ADD_TRAP = "add";
    private static final String MULTIPLY_TRAP = "multiply";
    private static final String DIVIDE_TRAP = "divide";
    private static final String SQRT_TRAP = "sqrt";
    private static final String ALIGN_TRAP = "align";
    private static final String TRUNC_TRAP = "trunc";
    private static final String NEXT_AFTER_TRAP = "nextAfter";
    private static final String LESS_THAN_TRAP = "lessThan";
    private static final String GREATER_THAN_TRAP = "greaterThan";
    private static final String NEW_INSTANCE_TRAP = "newInstance";
    protected int mant[];
    protected byte sign;
    protected int exp;
    protected byte nans;
    private final DfpField field;
}
