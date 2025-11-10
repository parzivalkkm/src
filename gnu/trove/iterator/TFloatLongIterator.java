// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatLongIterator.java

package gnu.trove.iterator;


// Referenced classes of package gnu.trove.iterator:
//            TAdvancingIterator

public interface TFloatLongIterator
    extends TAdvancingIterator
{

    public abstract float key();

    public abstract long value();

    public abstract long setValue(long l);
}
