// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DomHandler.java

package javax.xml.bind.annotation;

import javax.xml.bind.ValidationEventHandler;
import javax.xml.transform.Result;
import javax.xml.transform.Source;

public interface DomHandler
{

    public abstract Result createUnmarshaller(ValidationEventHandler validationeventhandler);

    public abstract Object getElement(Result result);

    public abstract Source marshal(Object obj, ValidationEventHandler validationeventhandler);
}
