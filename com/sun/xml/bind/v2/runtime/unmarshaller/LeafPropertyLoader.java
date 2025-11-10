// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LeafPropertyLoader.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.reflect.TransducedAccessor;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            Loader, UnmarshallingContext

public class LeafPropertyLoader extends Loader
{

    public LeafPropertyLoader(TransducedAccessor xacc)
    {
        super(true);
        this.xacc = xacc;
    }

    public void text(UnmarshallingContext.State state, CharSequence text)
        throws SAXException
    {
        try
        {
            xacc.parse(state.getPrev().getTarget(), text);
        }
        catch(AccessorException e)
        {
            handleGenericException(e, true);
        }
        catch(RuntimeException e)
        {
            handleParseConversionException(state, e);
        }
    }

    private final TransducedAccessor xacc;
}
