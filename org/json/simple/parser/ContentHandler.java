// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.json.simple.parser;

import java.io.IOException;

// Referenced classes of package org.json.simple.parser:
//            ParseException

public interface ContentHandler
{

    public abstract void startJSON()
        throws ParseException, IOException;

    public abstract void endJSON()
        throws ParseException, IOException;

    public abstract boolean startObject()
        throws ParseException, IOException;

    public abstract boolean endObject()
        throws ParseException, IOException;

    public abstract boolean startObjectEntry(String s)
        throws ParseException, IOException;

    public abstract boolean endObjectEntry()
        throws ParseException, IOException;

    public abstract boolean startArray()
        throws ParseException, IOException;

    public abstract boolean endArray()
        throws ParseException, IOException;

    public abstract boolean primitive(Object obj)
        throws ParseException, IOException;
}
