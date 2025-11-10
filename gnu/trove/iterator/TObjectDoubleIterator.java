// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TObjectDoubleIterator.java

package gnu.trove.iterator;


// Referenced classes of package gnu.trove.iterator:
//            TAdvancingIterator

public interface TObjectDoubleIterator
    extends TAdvancingIterator
{

    public abstract Object key();

    public abstract double value();

    public abstract double setValue(double d);
}
