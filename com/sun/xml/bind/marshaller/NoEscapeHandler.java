// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoEscapeHandler.java

package com.sun.xml.bind.marshaller;

import java.io.IOException;
import java.io.Writer;

// Referenced classes of package com.sun.xml.bind.marshaller:
//            CharacterEscapeHandler

public class NoEscapeHandler
    implements CharacterEscapeHandler
{

    public NoEscapeHandler()
    {
    }

    public void escape(char ch[], int start, int length, boolean isAttVal, Writer out)
        throws IOException
    {
        out.write(ch, start, length);
    }

    public static final NoEscapeHandler theInstance = new NoEscapeHandler();

}
