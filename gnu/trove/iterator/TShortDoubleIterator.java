// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortDoubleIterator.java

package gnu.trove.iterator;


// Referenced classes of package gnu.trove.iterator:
//            TAdvancingIterator

public interface TShortDoubleIterator
    extends TAdvancingIterator
{

    public abstract short key();

    public abstract double value();

    public abstract double setValue(double d);
}
