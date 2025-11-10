// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TPrimitiveIterator.java

package gnu.trove.iterator;


// Referenced classes of package gnu.trove.iterator:
//            TIterator

public interface TPrimitiveIterator
    extends TIterator
{

    public abstract boolean hasNext();

    public abstract void remove();
}
