// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveType.java

package polyglot.types;

import polyglot.util.Enum;

// Referenced classes of package polyglot.types:
//            Type, Named, TypeSystem

public interface PrimitiveType
    extends Type, Named
{
    public static class Kind extends Enum
    {

        public Kind(String name)
        {
            super(name);
        }
    }


    public abstract Kind kind();

    public abstract String wrapperTypeString(TypeSystem typesystem);

    public static final Kind VOID = new Kind("void");
    public static final Kind BOOLEAN = new Kind("boolean");
    public static final Kind BYTE = new Kind("byte");
    public static final Kind CHAR = new Kind("char");
    public static final Kind SHORT = new Kind("short");
    public static final Kind INT = new Kind("int");
    public static final Kind LONG = new Kind("long");
    public static final Kind FLOAT = new Kind("float");
    public static final Kind DOUBLE = new Kind("double");

}
