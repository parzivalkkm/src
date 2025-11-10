// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Resource.java

package javax.annotation;

import java.lang.annotation.Annotation;

public interface Resource
    extends Annotation
{
    public static final class AuthenticationType extends Enum
    {

        public static AuthenticationType[] values()
        {
            return (AuthenticationType[])$VALUES.clone();
        }

        public static AuthenticationType valueOf(String name)
        {
            return (AuthenticationType)Enum.valueOf(javax/annotation/Resource$AuthenticationType, name);
        }

        public static final AuthenticationType CONTAINER;
        public static final AuthenticationType APPLICATION;
        private static final AuthenticationType $VALUES[];

        static 
        {
            CONTAINER = new AuthenticationType("CONTAINER", 0);
            APPLICATION = new AuthenticationType("APPLICATION", 1);
            $VALUES = (new AuthenticationType[] {
                CONTAINER, APPLICATION
            });
        }

        private AuthenticationType(String s, int i)
        {
            super(s, i);
        }
    }


    public abstract String name();

    public abstract String lookup();

    public abstract Class type();

    public abstract AuthenticationType authenticationType();

    public abstract boolean shareable();

    public abstract String mappedName();

    public abstract String description();
}
