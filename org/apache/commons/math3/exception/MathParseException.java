// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MathParseException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.ExceptionContext;
import org.apache.commons.math3.exception.util.ExceptionContextProvider;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalStateException

public class MathParseException extends MathIllegalStateException
    implements ExceptionContextProvider
{

    public MathParseException(String wrong, int position, Class type)
    {
        getContext().addMessage(LocalizedFormats.CANNOT_PARSE_AS_TYPE, new Object[] {
            wrong, Integer.valueOf(position), type.getName()
        });
    }

    public MathParseException(String wrong, int position)
    {
        getContext().addMessage(LocalizedFormats.CANNOT_PARSE, new Object[] {
            wrong, Integer.valueOf(position)
        });
    }

    private static final long serialVersionUID = 0xac633757fcbb3b02L;
}
