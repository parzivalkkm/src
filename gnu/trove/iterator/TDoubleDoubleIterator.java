// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleDoubleIterator.java

package gnu.trove.iterator;


// Referenced classes of package gnu.trove.iterator:
//            TAdvancingIterator

public interface TDoubleDoubleIterator
    extends TAdvancingIterator
{

    public abstract double key();

    public abstract double value();

    public abstract double setValue(double d);
}
