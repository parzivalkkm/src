// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonLocalReturnControl.scala

package scala.runtime;

import scala.util.control.ControlThrowable;

// Referenced classes of package scala.runtime:
//            BoxesRunTime

public class NonLocalReturnControl extends Throwable
    implements ControlThrowable
{

    public Throwable scala$util$control$NoStackTrace$$super$fillInStackTrace()
    {
        return super.fillInStackTrace();
    }

    public Object key()
    {
        return key;
    }

    public Object value()
    {
        return value;
    }

    public final Throwable fillInStackTrace()
    {
        return this;
    }

    public boolean value$mcZ$sp()
    {
        return BoxesRunTime.unboxToBoolean(value());
    }

    public byte value$mcB$sp()
    {
        return BoxesRunTime.unboxToByte(value());
    }

    public char value$mcC$sp()
    {
        return BoxesRunTime.unboxToChar(value());
    }

    public double value$mcD$sp()
    {
        return BoxesRunTime.unboxToDouble(value());
    }

    public float value$mcF$sp()
    {
        return BoxesRunTime.unboxToFloat(value());
    }

    public int value$mcI$sp()
    {
        return BoxesRunTime.unboxToInt(value());
    }

    public long value$mcJ$sp()
    {
        return BoxesRunTime.unboxToLong(value());
    }

    public short value$mcS$sp()
    {
        return BoxesRunTime.unboxToShort(value());
    }

    public void value$mcV$sp()
    {
        value();
    }

    public boolean specInstance$()
    {
        return false;
    }

    public NonLocalReturnControl(Object key, Object value)
    {
        this.key = key;
        this.value = value;
        super();
        scala.util.control.NoStackTrace.class.$init$(this);
    }

    private final Object key;
    public final Object value;
}
