// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EntityRef.scala

package scala.xml;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.xml:
//            SpecialNode, Utility$

public class EntityRef extends SpecialNode
    implements Product, Serializable
{

    public String entityName()
    {
        return entityName;
    }

    public final boolean doCollectNamespaces()
    {
        return false;
    }

    public final boolean doTransform()
    {
        return false;
    }

    public String label()
    {
        return "#ENTITY";
    }

    public String text()
    {
        String s = entityName();
        "lt";
        if("lt" != null)
            break MISSING_BLOCK_LABEL_19;
        JVM INSTR pop ;
        if(s != null)
            break MISSING_BLOCK_LABEL_32;
        break MISSING_BLOCK_LABEL_26;
        s;
        equals();
        JVM INSTR ifeq 32;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_26;
_L2:
        break MISSING_BLOCK_LABEL_32;
        String s1;
        s1 = "<";
        break MISSING_BLOCK_LABEL_155;
        "gt";
        if("gt" != null)
            break MISSING_BLOCK_LABEL_46;
        JVM INSTR pop ;
        if(s != null)
            break MISSING_BLOCK_LABEL_59;
        break MISSING_BLOCK_LABEL_53;
        s;
        equals();
        JVM INSTR ifeq 59;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_53;
_L4:
        break MISSING_BLOCK_LABEL_59;
        s1 = ">";
        break MISSING_BLOCK_LABEL_155;
        "amp";
        if("amp" != null)
            break MISSING_BLOCK_LABEL_73;
        JVM INSTR pop ;
        if(s != null)
            break MISSING_BLOCK_LABEL_86;
        break MISSING_BLOCK_LABEL_80;
        s;
        equals();
        JVM INSTR ifeq 86;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_80;
_L6:
        break MISSING_BLOCK_LABEL_86;
        s1 = "&";
        break MISSING_BLOCK_LABEL_155;
        "apos";
        if("apos" != null)
            break MISSING_BLOCK_LABEL_100;
        JVM INSTR pop ;
        if(s != null)
            break MISSING_BLOCK_LABEL_113;
        break MISSING_BLOCK_LABEL_107;
        s;
        equals();
        JVM INSTR ifeq 113;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_107;
_L8:
        break MISSING_BLOCK_LABEL_113;
        s1 = "'";
        break MISSING_BLOCK_LABEL_155;
        "quot";
        if("quot" != null)
            break MISSING_BLOCK_LABEL_127;
        JVM INSTR pop ;
        if(s != null)
            break MISSING_BLOCK_LABEL_140;
        break MISSING_BLOCK_LABEL_134;
        s;
        equals();
        JVM INSTR ifeq 140;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_134;
_L10:
        break MISSING_BLOCK_LABEL_140;
        s1 = "\"";
        break MISSING_BLOCK_LABEL_155;
        s1 = Utility$.MODULE$.sbToString(new Serializable() {

            public final void apply(StringBuilder sb)
            {
                $outer.buildString(sb);
            }

            public final volatile Object apply(Object v1)
            {
                apply((StringBuilder)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final EntityRef $outer;

            public 
            {
                if(EntityRef.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = EntityRef.this;
                    super();
                    return;
                }
            }
        }
);
        return s1;
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        return sb.append("&").append(entityName()).append(";");
    }

    public EntityRef copy(String entityName)
    {
        return new EntityRef(entityName);
    }

    public String copy$default$1()
    {
        return entityName();
    }

    public String productPrefix()
    {
        return "EntityRef";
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
            return entityName();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public EntityRef(String entityName)
    {
        this.entityName = entityName;
        super();
        scala.Product.class.$init$(this);
    }

    private final String entityName;
}
