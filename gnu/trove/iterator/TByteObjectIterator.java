// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteObjectIterator.java

package gnu.trove.iterator;


// Referenced classes of package gnu.trove.iterator:
//            TAdvancingIterator

public interface TByteObjectIterator
    extends TAdvancingIterator
{

    public abstract byte key();

    public abstract Object value();

    public abstract Object setValue(Object obj);
}
