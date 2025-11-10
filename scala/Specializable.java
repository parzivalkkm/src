// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Specializable.scala

package scala;


// Referenced classes of package scala:
//            SpecializableCompanion

public interface Specializable
    extends SpecializableCompanion
{
    public static class Group
        implements SpecializedGroup
    {

        public Group(Object value)
        {
        }
    }

    public static interface SpecializedGroup
    {
    }

}
