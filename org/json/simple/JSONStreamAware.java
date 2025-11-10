// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.json.simple;

import java.io.IOException;
import java.io.Writer;

public interface JSONStreamAware
{

    public abstract void writeJSONString(Writer writer)
        throws IOException;
}
