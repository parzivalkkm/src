// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Pcdata.java

package com.sun.xml.bind.v2.runtime.output;

import java.io.IOException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            UTF8XmlOutput

public abstract class Pcdata
    implements CharSequence
{

    public Pcdata()
    {
    }

    public abstract void writeTo(UTF8XmlOutput utf8xmloutput)
        throws IOException;

    public void writeTo(char buf[], int start)
    {
        toString().getChars(0, length(), buf, start);
    }

    public abstract String toString();
}
