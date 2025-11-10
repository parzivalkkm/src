// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DataContentHandlerFactory.java

package javax.activation;


// Referenced classes of package javax.activation:
//            DataContentHandler

public interface DataContentHandlerFactory
{

    public abstract DataContentHandler createDataContentHandler(String s);
}
