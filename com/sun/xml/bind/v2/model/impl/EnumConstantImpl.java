// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumConstantImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.core.EnumConstant;
import com.sun.xml.bind.v2.model.core.EnumLeafInfo;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            EnumLeafInfoImpl

class EnumConstantImpl
    implements EnumConstant
{

    public EnumConstantImpl(EnumLeafInfoImpl owner, String name, String lexical, EnumConstantImpl next)
    {
        this.lexical = lexical;
        this.owner = owner;
        this.name = name;
        this.next = next;
    }

    public EnumLeafInfo getEnclosingClass()
    {
        return owner;
    }

    public final String getLexicalValue()
    {
        return lexical;
    }

    public final String getName()
    {
        return name;
    }

    protected final String lexical;
    protected final EnumLeafInfoImpl owner;
    protected final String name;
    protected final EnumConstantImpl next;
}
