// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotElemValPair.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            ElemValPair, jasError, AnnotationAttr, ClassEnv

public class AnnotElemValPair extends ElemValPair
{

    void resolve(ClassEnv e)
    {
        super.resolve(e);
        attr.resolve(e);
    }

    public AnnotElemValPair(String name, char kind, AnnotationAttr attr)
    {
        super(name, kind);
        this.attr = attr;
    }

    int size()
    {
        return super.size() + attr.size();
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        super.write(e, out);
        attr.write(e, out);
    }

    AnnotationAttr attr;
}
