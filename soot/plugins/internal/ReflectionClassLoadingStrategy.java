// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectionClassLoadingStrategy.java

package soot.plugins.internal;


// Referenced classes of package soot.plugins.internal:
//            ClassLoadingStrategy

public class ReflectionClassLoadingStrategy
    implements ClassLoadingStrategy
{

    public ReflectionClassLoadingStrategy()
    {
    }

    public Object create(String className)
        throws ClassNotFoundException, InstantiationException
    {
        Class clazz = Class.forName(className);
        try
        {
            return clazz.newInstance();
        }
        catch(IllegalAccessException e)
        {
            throw new InstantiationException((new StringBuilder()).append("Failed to create instance of ").append(className).append(" due to access restrictions.").toString());
        }
    }
}
