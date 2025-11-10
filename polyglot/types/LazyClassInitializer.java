// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LazyClassInitializer.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            ParsedClassType

public interface LazyClassInitializer
{

    public abstract boolean fromClassFile();

    public abstract void initConstructors(ParsedClassType parsedclasstype);

    public abstract void initMethods(ParsedClassType parsedclasstype);

    public abstract void initFields(ParsedClassType parsedclasstype);

    public abstract void initMemberClasses(ParsedClassType parsedclasstype);

    public abstract void initInterfaces(ParsedClassType parsedclasstype);
}
