// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationDefaultAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            AsciiCP, jasError, ClassEnv, ElemValPair, 
//            CP

public class AnnotationDefaultAttr
{

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr);
        elem.resolve(e);
    }

    public AnnotationDefaultAttr(ElemValPair s)
    {
        elem = s;
    }

    int size()
    {
        return elem.size();
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(size());
        elem.write(e, out);
    }

    static CP attr = new AsciiCP("AnnotationDefault");
    ElemValPair elem;

}
