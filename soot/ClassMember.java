// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassMember.java

package soot;


// Referenced classes of package soot:
//            SootClass

public interface ClassMember
{

    public abstract SootClass getDeclaringClass();

    public abstract boolean isDeclared();

    public abstract boolean isPhantom();

    public abstract void setPhantom(boolean flag);

    public abstract boolean isProtected();

    public abstract boolean isPrivate();

    public abstract boolean isPublic();

    public abstract boolean isStatic();

    public abstract void setModifiers(int i);

    public abstract int getModifiers();
}
