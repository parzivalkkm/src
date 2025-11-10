// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BufferedIterator.scala

package scala.collection;


// Referenced classes of package scala.collection:
//            Iterator

public interface BufferedIterator
    extends Iterator
{

    public abstract Object head();

    public abstract BufferedIterator buffered();
}
