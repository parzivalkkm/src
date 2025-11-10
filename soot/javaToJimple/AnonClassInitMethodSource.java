// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnonClassInitMethodSource.java

package soot.javaToJimple;

import polyglot.types.ClassType;
import soot.*;

// Referenced classes of package soot.javaToJimple:
//            PolyglotMethodSource, AnonInitBodyBuilder

public class AnonClassInitMethodSource extends PolyglotMethodSource
{

    public AnonClassInitMethodSource()
    {
        isSubType = false;
        superOuterType = null;
        thisOuterType = null;
    }

    public void hasOuterRef(boolean b)
    {
        hasOuterRef = b;
    }

    public boolean hasOuterRef()
    {
        return hasOuterRef;
    }

    public void hasQualifier(boolean b)
    {
        hasQualifier = b;
    }

    public boolean hasQualifier()
    {
        return hasQualifier;
    }

    public void inStaticMethod(boolean b)
    {
        inStaticMethod = b;
    }

    public boolean inStaticMethod()
    {
        return inStaticMethod;
    }

    public void isSubType(boolean b)
    {
        isSubType = b;
    }

    public boolean isSubType()
    {
        return isSubType;
    }

    public void superOuterType(Type t)
    {
        superOuterType = t;
    }

    public Type superOuterType()
    {
        return superOuterType;
    }

    public void thisOuterType(Type t)
    {
        thisOuterType = t;
    }

    public Type thisOuterType()
    {
        return thisOuterType;
    }

    public void polyglotType(ClassType type)
    {
        polyglotType = type;
    }

    public ClassType polyglotType()
    {
        return polyglotType;
    }

    public void anonType(ClassType type)
    {
        anonType = type;
    }

    public ClassType anonType()
    {
        return anonType;
    }

    public Body getBody(SootMethod sootMethod, String phaseName)
    {
        AnonInitBodyBuilder aibb = new AnonInitBodyBuilder();
        soot.jimple.JimpleBody body = aibb.createBody(sootMethod);
        PackManager.v().getPack("jj").apply(body);
        return body;
    }

    public Type outerClassType()
    {
        return outerClassType;
    }

    public void outerClassType(Type type)
    {
        outerClassType = type;
    }

    private boolean hasOuterRef;
    private boolean hasQualifier;
    private boolean inStaticMethod;
    private boolean isSubType;
    private Type superOuterType;
    private Type thisOuterType;
    private ClassType polyglotType;
    private ClassType anonType;
    private Type outerClassType;
}
