// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnmarshallerHandler.java

package javax.xml.bind;

import org.xml.sax.ContentHandler;

// Referenced classes of package javax.xml.bind:
//            JAXBException

public interface UnmarshallerHandler
    extends ContentHandler
{

    public abstract Object getResult()
        throws JAXBException, IllegalStateException;
}
