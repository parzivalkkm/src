// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SchemaOutputResolver.java

package javax.xml.bind;

import java.io.IOException;
import javax.xml.transform.Result;

public abstract class SchemaOutputResolver
{

    public SchemaOutputResolver()
    {
    }

    public abstract Result createOutput(String s, String s1)
        throws IOException;
}
