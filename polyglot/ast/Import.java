// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Import.java

package polyglot.ast;

import polyglot.util.Enum;

// Referenced classes of package polyglot.ast:
//            Node

public interface Import
    extends Node
{
    public static class Kind extends Enum
    {

        public Kind(String name)
        {
            super(name);
        }
    }


    public abstract String name();

    public abstract Import name(String s);

    public abstract Kind kind();

    public abstract Import kind(Kind kind1);

    public static final Kind CLASS = new Kind("class");
    public static final Kind PACKAGE = new Kind("package");

}
