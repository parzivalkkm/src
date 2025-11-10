// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DfpDec.java

package org.apache.commons.math3.dfp;


// Referenced classes of package org.apache.commons.math3.dfp:
//            Dfp, DfpField

public class DfpDec extends Dfp
{

    protected DfpDec(DfpField factory)
    {
        super(factory);
    }

    protected DfpDec(DfpField factory, byte x)
    {
        super(factory, x);
    }

    protected DfpDec(DfpField factory, int x)
    {
        super(factory, x);
    }

    protected DfpDec(DfpField factory, long x)
    {
        super(factory, x);
    }

    protected DfpDec(DfpField factory, double x)
    {
        super(factory, x);
        round(0);
    }

    public DfpDec(Dfp d)
    {
        super(d);
        round(0);
    }

    protected DfpDec(DfpField factory, String s)
    {
        super(factory, s);
        round(0);
    }

    protected DfpDec(DfpField factory, byte sign, byte nans)
    {
        super(factory, sign, nans);
    }

    public Dfp newInstance()
    {
        return new DfpDec(getField());
    }

    public Dfp newInstance(byte x)
    {
        return new DfpDec(getField(), x);
    }

    public Dfp newInstance(int x)
    {
        return new DfpDec(getField(), x);
    }

    public Dfp newInstance(long x)
    {
        return new DfpDec(getField(), x);
    }

    public Dfp newInstance(double x)
    {
        return new DfpDec(getField(), x);
    }

    public Dfp newInstance(Dfp d)
    {
        if(getField().getRadixDigits() != d.getField().getRadixDigits())
        {
            getField().setIEEEFlagsBits(1);
            Dfp result = newInstance(getZero());
            result.nans = 3;
            return dotrap(1, "newInstance", d, result);
        } else
        {
            return new DfpDec(d);
        }
    }

    public Dfp newInstance(String s)
    {
        return new DfpDec(getField(), s);
    }

    public Dfp newInstance(byte sign, byte nans)
    {
        return new DfpDec(getField(), sign, nans);
    }

    protected int getDecimalDigits()
    {
        return getRadixDigits() * 4 - 3;
    }

    protected int round(int in)
    {
        int msb = mant[mant.length - 1];
        if(msb == 0)
            return 0;
        int cmaxdigits = mant.length * 4;
        int lsbthreshold;
        for(lsbthreshold = 1000; lsbthreshold > msb;)
        {
            lsbthreshold /= 10;
            cmaxdigits--;
        }

        int digits = getDecimalDigits();
        int lsbshift = cmaxdigits - digits;
        int lsd = lsbshift / 4;
        lsbthreshold = 1;
        for(int i = 0; i < lsbshift % 4; i++)
            lsbthreshold *= 10;

        int lsb = mant[lsd];
        if(lsbthreshold <= 1 && digits == 4 * mant.length - 3)
            return super.round(in);
        int discarded = in;
        int n;
        if(lsbthreshold == 1)
        {
            n = (mant[lsd - 1] / 1000) % 10;
            mant[lsd - 1] %= 1000;
            discarded |= mant[lsd - 1];
        } else
        {
            n = ((lsb * 10) / lsbthreshold) % 10;
            discarded |= lsb % (lsbthreshold / 10);
        }
        for(int i = 0; i < lsd; i++)
        {
            discarded |= mant[i];
            mant[i] = 0;
        }

        mant[lsd] = (lsb / lsbthreshold) * lsbthreshold;
        static class _cls1
        {

            static final int $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[];

            static 
            {
                $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode = new int[DfpField.RoundingMode.values().length];
                try
                {
                    $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_DOWN.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_UP.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_HALF_UP.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_HALF_DOWN.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_HALF_EVEN.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_HALF_ODD.ordinal()] = 6;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_CEIL.ordinal()] = 7;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$dfp$DfpField$RoundingMode[DfpField.RoundingMode.ROUND_FLOOR.ordinal()] = 8;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        boolean inc;
        switch(_cls1..SwitchMap.org.apache.commons.math3.dfp.DfpField.RoundingMode[getField().getRoundingMode().ordinal()])
        {
        case 1: // '\001'
            inc = false;
            break;

        case 2: // '\002'
            inc = n != 0 || discarded != 0;
            break;

        case 3: // '\003'
            inc = n >= 5;
            break;

        case 4: // '\004'
            inc = n > 5;
            break;

        case 5: // '\005'
            inc = n > 5 || n == 5 && discarded != 0 || n == 5 && discarded == 0 && (lsb / lsbthreshold & 1) == 1;
            break;

        case 6: // '\006'
            inc = n > 5 || n == 5 && discarded != 0 || n == 5 && discarded == 0 && (lsb / lsbthreshold & 1) == 0;
            break;

        case 7: // '\007'
            inc = sign == 1 && (n != 0 || discarded != 0);
            break;

        case 8: // '\b'
        default:
            inc = sign == -1 && (n != 0 || discarded != 0);
            break;
        }
        if(inc)
        {
            int rh = lsbthreshold;
            for(int i = lsd; i < mant.length; i++)
            {
                int r = mant[i] + rh;
                rh = r / 10000;
                mant[i] = r % 10000;
            }

            if(rh != 0)
            {
                shiftRight();
                mant[mant.length - 1] = rh;
            }
        }
        if(exp < -32767)
        {
            getField().setIEEEFlagsBits(8);
            return 8;
        }
        if(exp > 32768)
        {
            getField().setIEEEFlagsBits(4);
            return 4;
        }
        if(n != 0 || discarded != 0)
        {
            getField().setIEEEFlagsBits(16);
            return 16;
        } else
        {
            return 0;
        }
    }

    public Dfp nextAfter(Dfp x)
    {
        String trapName = "nextAfter";
        if(getField().getRadixDigits() != x.getField().getRadixDigits())
        {
            getField().setIEEEFlagsBits(1);
            Dfp result = newInstance(getZero());
            result.nans = 3;
            return dotrap(1, "nextAfter", x, result);
        }
        boolean up = false;
        if(lessThan(x))
            up = true;
        if(equals(x))
            return newInstance(x);
        if(lessThan(getZero()))
            up = !up;
        Dfp result;
        if(up)
        {
            Dfp inc = power10((intLog10() - getDecimalDigits()) + 1);
            inc = copysign(inc, this);
            if(equals(getZero()))
                inc = power10K(-32767 - mant.length - 1);
            if(inc.equals(getZero()))
                result = copysign(newInstance(getZero()), this);
            else
                result = add(inc);
        } else
        {
            Dfp inc = power10(intLog10());
            inc = copysign(inc, this);
            if(equals(inc))
                inc = inc.divide(power10(getDecimalDigits()));
            else
                inc = inc.divide(power10(getDecimalDigits() - 1));
            if(equals(getZero()))
                inc = power10K(-32767 - mant.length - 1);
            if(inc.equals(getZero()))
                result = copysign(newInstance(getZero()), this);
            else
                result = subtract(inc);
        }
        if(result.classify() == 1 && classify() != 1)
        {
            getField().setIEEEFlagsBits(16);
            result = dotrap(16, "nextAfter", x, result);
        }
        if(result.equals(getZero()) && !equals(getZero()))
        {
            getField().setIEEEFlagsBits(16);
            result = dotrap(16, "nextAfter", x, result);
        }
        return result;
    }
}
