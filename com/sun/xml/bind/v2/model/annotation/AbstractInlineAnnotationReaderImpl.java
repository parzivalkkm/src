// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInlineAnnotationReaderImpl.java

package com.sun.xml.bind.v2.model.annotation;

import com.sun.xml.bind.v2.model.core.ErrorHandler;
import com.sun.xml.bind.v2.runtime.IllegalAnnotationException;
import java.lang.annotation.Annotation;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            AnnotationReader, Messages, Locatable

public abstract class AbstractInlineAnnotationReaderImpl
    implements AnnotationReader
{

    public AbstractInlineAnnotationReaderImpl()
    {
    }

    public void setErrorHandler(ErrorHandler errorHandler)
    {
        if(errorHandler == null)
        {
            throw new IllegalArgumentException();
        } else
        {
            this.errorHandler = errorHandler;
            return;
        }
    }

    public final ErrorHandler getErrorHandler()
    {
        if(!$assertionsDisabled && errorHandler == null)
            throw new AssertionError("error handler must be set before use");
        else
            return errorHandler;
    }

    public final Annotation getMethodAnnotation(Class annotation, Object getter, Object setter, Locatable srcPos)
    {
        Annotation a1 = getter != null ? getMethodAnnotation(annotation, getter, srcPos) : null;
        Annotation a2 = setter != null ? getMethodAnnotation(annotation, setter, srcPos) : null;
        if(a1 == null)
            if(a2 == null)
                return null;
            else
                return a2;
        if(a2 == null)
        {
            return a1;
        } else
        {
            getErrorHandler().error(new IllegalAnnotationException(Messages.DUPLICATE_ANNOTATIONS.format(new Object[] {
                annotation.getName(), fullName(getter), fullName(setter)
            }), a1, a2));
            return a1;
        }
    }

    public boolean hasMethodAnnotation(Class annotation, String propertyName, Object getter, Object setter, Locatable srcPos)
    {
        boolean x = getter != null && hasMethodAnnotation(annotation, getter);
        boolean y = setter != null && hasMethodAnnotation(annotation, setter);
        if(x && y)
            getMethodAnnotation(annotation, getter, setter, srcPos);
        return x || y;
    }

    protected abstract String fullName(Object obj);

    private ErrorHandler errorHandler;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/annotation/AbstractInlineAnnotationReaderImpl.desiredAssertionStatus();

}
