// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSyntax.scala

package scala.util.parsing.ast;

import scala.util.parsing.input.Positional;

/**
 * @deprecated Interface AbstractSyntax is deprecated
 */

public interface AbstractSyntax
{
    public interface Element
        extends Positional
    {
    }

    public interface NameElement
        extends Element
    {

        public abstract String name();

        public abstract boolean equals(Object obj);

        public abstract AbstractSyntax scala$util$parsing$ast$AbstractSyntax$NameElement$$$outer();
    }

    public abstract class NameElement.class
    {

        public static boolean equals(NameElement $this, Object that)
        {
            String s;
            String s1;
            if(!(that instanceof NameElement) || ((NameElement)that).outer() != $this.outer())
                break MISSING_BLOCK_LABEL_72;
            NameElement nameelement = (NameElement)that;
            s1 = nameelement.name();
            s1;
            s1;
            s = $this.name();
            JVM INSTR ifnonnull 55;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_47;
_L2:
            break MISSING_BLOCK_LABEL_55;
            JVM INSTR pop ;
            if(s != null)
                break MISSING_BLOCK_LABEL_66;
            break MISSING_BLOCK_LABEL_62;
            s;
            equals();
            JVM INSTR ifeq 66;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_62;
_L4:
            break MISSING_BLOCK_LABEL_66;
            flag = true;
            break MISSING_BLOCK_LABEL_75;
            boolean flag;
            flag = false;
            break MISSING_BLOCK_LABEL_75;
            flag = false;
            return flag;
        }

        public static void $init$(NameElement nameelement)
        {
        }
    }

}
