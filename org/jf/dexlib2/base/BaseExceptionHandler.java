// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseExceptionHandler.java

package org.jf.dexlib2.base;

import com.google.common.base.Objects;
import com.google.common.primitives.Ints;
import java.util.Comparator;
import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.iface.ExceptionHandler;
import org.jf.dexlib2.iface.reference.TypeReference;

public abstract class BaseExceptionHandler
    implements ExceptionHandler
{

    public BaseExceptionHandler()
    {
    }

    public TypeReference getExceptionTypeReference()
    {
        final String exceptionType = getExceptionType();
        if(exceptionType == null)
            return null;
        else
            return new BaseTypeReference() {

                public String getType()
                {
                    return exceptionType;
                }

                final String val$exceptionType;
                final BaseExceptionHandler this$0;

            
            {
                this.this$0 = BaseExceptionHandler.this;
                exceptionType = s;
                super();
            }
            }
;
    }

    public int hashCode()
    {
        String exceptionType = getExceptionType();
        int hashCode = exceptionType != null ? exceptionType.hashCode() : 0;
        return hashCode * 31 + getHandlerCodeAddress();
    }

    public boolean equals(Object o)
    {
        if(o instanceof ExceptionHandler)
        {
            ExceptionHandler other = (ExceptionHandler)o;
            return Objects.equal(getExceptionType(), other.getExceptionType()) && getHandlerCodeAddress() == other.getHandlerCodeAddress();
        } else
        {
            return false;
        }
    }

    public int compareTo(ExceptionHandler o)
    {
        String exceptionType = getExceptionType();
        if(exceptionType == null)
        {
            if(o.getExceptionType() != null)
                return 1;
        } else
        {
            String otherExceptionType = o.getExceptionType();
            if(otherExceptionType == null)
                return -1;
            int res = exceptionType.compareTo(o.getExceptionType());
            if(res != 0)
                return res;
        }
        return Ints.compare(getHandlerCodeAddress(), o.getHandlerCodeAddress());
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((ExceptionHandler)obj);
    }

    public static final Comparator BY_EXCEPTION = new Comparator() {

        public int compare(ExceptionHandler o1, ExceptionHandler o2)
        {
            String exceptionType1 = o1.getExceptionType();
            if(exceptionType1 == null)
                return o2.getExceptionType() == null ? 0 : 1;
            String exceptionType2 = o2.getExceptionType();
            if(exceptionType2 == null)
                return -1;
            else
                return exceptionType1.compareTo(o2.getExceptionType());
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((ExceptionHandler)obj, (ExceptionHandler)obj1);
        }

    }
;

}
