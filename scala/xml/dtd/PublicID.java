// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExternalID.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.Iterator;
import scala.collection.immutable.Nil$;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;
import scala.xml.MetaData;
import scala.xml.Node$;
import scala.xml.parsing.TokenTests;

// Referenced classes of package scala.xml.dtd:
//            ExternalID, PublicID$

public class PublicID extends ExternalID
    implements Product, Serializable
{

    public static Function1 tupled()
    {
        return PublicID$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return PublicID$.MODULE$.curried();
    }

    public String publicId()
    {
        return publicId;
    }

    public String systemId()
    {
        return systemId;
    }

    public String label()
    {
        return "#PI";
    }

    public MetaData attribute()
    {
        return Node$.MODULE$.NoAttributes();
    }

    public Nil$ child()
    {
        return Nil$.MODULE$;
    }

    public PublicID copy(String publicId, String systemId)
    {
        return new PublicID(publicId, systemId);
    }

    public String copy$default$1()
    {
        return publicId();
    }

    public String copy$default$2()
    {
        return systemId();
    }

    public String productPrefix()
    {
        return "PublicID";
    }

    public int productArity()
    {
        return 2;
    }

    public Object productElement(int x$1)
    {
        x$1;
        JVM INSTR tableswitch 0 1: default 24
    //                   0 46
    //                   1 39;
           goto _L1 _L2 _L3
_L1:
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
        systemId();
          goto _L4
_L2:
        publicId();
_L4:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof PublicID;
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
        if(x$1 instanceof PublicID)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        PublicID publicid;
        String s2;
        publicid = (PublicID)x$1;
        s2 = publicId();
        s2;
        s2;
        s = publicid.publicId();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(s == null) goto _L8; else goto _L7
_L6:
        s;
        equals();
        JVM INSTR ifeq 103;
           goto _L8 _L7
_L8:
        String s1;
        String s3 = systemId();
        s3;
        s3;
        s1 = publicid.systemId();
        JVM INSTR ifnonnull 82;
           goto _L9 _L10
_L9:
        JVM INSTR pop ;
        if(s1 == null) goto _L11; else goto _L7
_L10:
        s1;
        equals();
        JVM INSTR ifeq 103;
           goto _L11 _L7
_L11:
        if(!publicid.canEqual(this)) goto _L7; else goto _L12
_L12:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L13
_L4:
        false;
_L13:
        return;
    }

    public PublicID(String publicId, String systemId)
    {
        this.publicId = publicId;
        this.systemId = systemId;
        super();
        scala.Product.class.$init$(this);
        if(checkPubID(publicId))
        {
            if(systemId == null || checkSysID(systemId))
                return;
            else
                throw new IllegalArgumentException("can't use both \" and ' in systemId");
        } else
        {
            throw new IllegalArgumentException("publicId must consist of PubidChars");
        }
    }

    private final String publicId;
    private final String systemId;
}
