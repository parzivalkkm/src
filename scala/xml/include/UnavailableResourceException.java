// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnavailableResourceException.scala

package scala.xml.include;


// Referenced classes of package scala.xml.include:
//            XIncludeException

public class UnavailableResourceException extends XIncludeException
{

    public UnavailableResourceException(String message)
    {
        super(message);
    }

    public UnavailableResourceException()
    {
        this(null);
    }
}
