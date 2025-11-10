// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParserFactory.java

package org.graphstream.util.parser;

import java.io.Reader;

// Referenced classes of package org.graphstream.util.parser:
//            Parser

public interface ParserFactory
{

    public abstract Parser newParser(Reader reader);
}
