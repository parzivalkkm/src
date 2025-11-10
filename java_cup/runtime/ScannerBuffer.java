// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScannerBuffer.java

package java_cup.runtime;

import java.util.*;

// Referenced classes of package java_cup.runtime:
//            Scanner, Symbol

public class ScannerBuffer
    implements Scanner
{

    public ScannerBuffer(Scanner inner)
    {
        buffer = new LinkedList();
        this.inner = inner;
    }

    public List getBuffered()
    {
        return Collections.unmodifiableList(buffer);
    }

    public Symbol next_token()
        throws Exception
    {
        Symbol buffered = inner.next_token();
        buffer.add(buffered);
        return buffered;
    }

    private Scanner inner;
    private List buffer;
}
