// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortObjectIterator.java

package gnu.trove.iterator;


// Referenced classes of package gnu.trove.iterator:
//            TAdvancingIterator

public interface TShortObjectIterator
    extends TAdvancingIterator
{

    public abstract short key();

    public abstract Object value();

    public abstract Object setValue(Object obj);
}
