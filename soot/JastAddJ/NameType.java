// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NameType.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            Access, VarAccess, PackageAccess, AmbiguousAccess, 
//            PackageOrTypeAccess, TypeAccess

public class NameType
{

    private NameType()
    {
    }

    public Access reclassify(String name, int start, int end)
    {
        throw new Error((new StringBuilder()).append("Can not reclassify ParseName node ").append(name).toString());
    }


    public static final NameType NO_NAME = new NameType();
    public static final NameType PACKAGE_NAME = new NameType() {

        public Access reclassify(String name, int start, int end)
        {
            return new PackageAccess(name, start, end);
        }

    }
;
    public static final NameType TYPE_NAME = new NameType() {

        public Access reclassify(String name, int start, int end)
        {
            return new TypeAccess(name, start, end);
        }

    }
;
    public static final NameType PACKAGE_OR_TYPE_NAME = new NameType() {

        public Access reclassify(String name, int start, int end)
        {
            return new PackageOrTypeAccess(name, start, end);
        }

    }
;
    public static final NameType AMBIGUOUS_NAME = new NameType() {

        public Access reclassify(String name, int start, int end)
        {
            return new AmbiguousAccess(name, start, end);
        }

    }
;
    public static final NameType METHOD_NAME = new NameType();
    public static final NameType ARRAY_TYPE_NAME = new NameType();
    public static final NameType ARRAY_READ_NAME = new NameType();
    public static final NameType EXPRESSION_NAME = new NameType() {

        public Access reclassify(String name, int start, int end)
        {
            return new VarAccess(name, start, end);
        }

    }
;

}
