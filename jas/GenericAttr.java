// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            AsciiCP, jasError, ClassEnv, CP

public class GenericAttr
{

    public GenericAttr(String name, byte data[])
    {
        attr_name = new AsciiCP(name);
        this.data = data;
    }

    public GenericAttr(CP name, byte data[])
    {
        attr_name = name;
        this.data = data;
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr_name);
    }

    int size()
    {
        return 6 + data.length;
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr_name));
        out.writeInt(data.length);
        out.write(data);
    }

    CP attr_name;
    byte data[];
}
