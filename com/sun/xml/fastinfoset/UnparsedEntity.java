// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnparsedEntity.java

package com.sun.xml.fastinfoset;


// Referenced classes of package com.sun.xml.fastinfoset:
//            Notation

public class UnparsedEntity extends Notation
{

    public UnparsedEntity(String _name, String _systemIdentifier, String _publicIdentifier, String _notationName)
    {
        super(_name, _systemIdentifier, _publicIdentifier);
        notationName = _notationName;
    }

    public final String notationName;
}
