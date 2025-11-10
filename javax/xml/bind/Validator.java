// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Validator.java

package javax.xml.bind;


// Referenced classes of package javax.xml.bind:
//            JAXBException, PropertyException, ValidationEventHandler

/**
 * @deprecated Interface Validator is deprecated
 */

public interface Validator
{

    /**
     * @deprecated Method setEventHandler is deprecated
     */

    public abstract void setEventHandler(ValidationEventHandler validationeventhandler)
        throws JAXBException;

    /**
     * @deprecated Method getEventHandler is deprecated
     */

    public abstract ValidationEventHandler getEventHandler()
        throws JAXBException;

    /**
     * @deprecated Method validate is deprecated
     */

    public abstract boolean validate(Object obj)
        throws JAXBException;

    /**
     * @deprecated Method validateRoot is deprecated
     */

    public abstract boolean validateRoot(Object obj)
        throws JAXBException;

    /**
     * @deprecated Method setProperty is deprecated
     */

    public abstract void setProperty(String s, Object obj)
        throws PropertyException;

    /**
     * @deprecated Method getProperty is deprecated
     */

    public abstract Object getProperty(String s)
        throws PropertyException;
}
