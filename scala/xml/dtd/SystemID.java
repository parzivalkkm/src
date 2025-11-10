// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExternalID.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.*;
import scala.xml.parsing.TokenTests;

// Referenced classes of package scala.xml.dtd:
//            ExternalID, SystemID$

public class SystemID extends ExternalID
    implements Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return SystemID$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return SystemID$.MODULE$.compose(function1);
    }

    public String systemId()
    {
        return systemId;
    }

    public Null$ publicId()
    {
        return publicId;
    }

    public SystemID copy(String systemId)
    {
        return new SystemID(systemId);
    }

    public String copy$default$1()
    {
        return systemId();
    }

    public String productPrefix()
    {
        return "SystemID";
    }

    public int productArity()
    {
        return 1;
    }

    public Object productElement(int x$1)
    {
        switch(x$1)
        {
        default:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

        case 0: // '\0'
            return systemId();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof SystemID;
    }

    public int hashCode()
    {
        return ScalaRunTime$.MODULE$._hashCode(this);
    }

    public boolean equals(Object x$1)
    {
        if(this == x$1) goto _L2; else goto _L1
_L1:
        boolean flag;
        if(x$1 instanceof SystemID)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        SystemID systemid;
        String s1;
        systemid = (SystemID)x$1;
        s1 = systemId();
        s1;
        s1;
        s = systemid.systemId();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(s == null) goto _L8; else goto _L7
_L6:
        s;
        equals();
        JVM INSTR ifeq 71;
           goto _L8 _L7
_L8:
        if(!systemid.canEqual(this)) goto _L7; else goto _L9
_L9:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L10
_L4:
        false;
_L10:
        return;
    }

    public volatile String publicId()
    {
        publicId();
        return null;
    }

    public SystemID(String systemId)
    {
        this.systemId = systemId;
        super();
        scala.Product.class.$init$(this);
        if(checkSysID(systemId))
            return;
        else
            throw new IllegalArgumentException("can't use both \" and ' in systemId");
    }

    private final String systemId;
    private final Null$ publicId = null;
}
