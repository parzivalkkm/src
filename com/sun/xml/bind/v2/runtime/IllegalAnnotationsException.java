// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IllegalAnnotationsException.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.v2.model.core.ErrorHandler;
import java.util.*;
import javax.xml.bind.JAXBException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            IllegalAnnotationException

public class IllegalAnnotationsException extends JAXBException
{
    public static class Builder
        implements ErrorHandler
    {

        public void error(IllegalAnnotationException e)
        {
            list.add(e);
        }

        public void check()
            throws IllegalAnnotationsException
        {
            if(list.isEmpty())
                return;
            else
                throw new IllegalAnnotationsException(list);
        }

        private final List list = new ArrayList();

        public Builder()
        {
        }
    }


    public IllegalAnnotationsException(List errors)
    {
        super((new StringBuilder()).append(errors.size()).append(" counts of IllegalAnnotationExceptions").toString());
        if(!$assertionsDisabled && errors.isEmpty())
        {
            throw new AssertionError("there must be at least one error");
        } else
        {
            this.errors = Collections.unmodifiableList(new ArrayList(errors));
            return;
        }
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append('\n');
        IllegalAnnotationException error;
        for(Iterator iterator = errors.iterator(); iterator.hasNext(); sb.append(error.toString()).append('\n'))
            error = (IllegalAnnotationException)iterator.next();

        return sb.toString();
    }

    public List getErrors()
    {
        return errors;
    }

    private final List errors;
    private static final long serialVersionUID = 1L;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/IllegalAnnotationsException.desiredAssertionStatus();

}
