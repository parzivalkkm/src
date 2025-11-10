// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrintBeanInfo.java

package org.jfree.xml.generator.model;

import java.beans.*;
import java.io.PrintStream;

public class PrintBeanInfo
{

    private PrintBeanInfo()
    {
    }

    public static void print(Class c)
    {
        try
        {
            System.out.println("Class: " + c.getName());
            System.out.println("========================================================================");
            BeanInfo bi = Introspector.getBeanInfo(c, c.getSuperclass());
            PropertyDescriptor pd[] = bi.getPropertyDescriptors();
            for(int i = 0; i < pd.length; i++)
            {
                System.out.println("Property: " + pd[i].getDisplayName());
                System.out.println("---------------------------------------------------------------------");
                System.out.println(" ( " + pd[i].getShortDescription() + ")");
                if(pd[i] instanceof IndexedPropertyDescriptor)
                {
                    IndexedPropertyDescriptor id = (IndexedPropertyDescriptor)pd[i];
                    System.out.println("  - idx-type   : " + id.getIndexedPropertyType());
                    System.out.println("  - idx-read   : " + id.getIndexedReadMethod());
                    System.out.println("  - idx-write  : " + id.getIndexedWriteMethod());
                } else
                {
                    System.out.println("  - type       : " + pd[i].getPropertyType());
                    System.out.println("  - read       : " + pd[i].getReadMethod());
                    System.out.println("  - write      : " + pd[i].getWriteMethod());
                }
                System.out.println("  - bound      : " + pd[i].isBound());
                System.out.println("  - constrained: " + pd[i].isConstrained());
            }

        }
        catch(IntrospectionException ie)
        {
            ie.printStackTrace();
        }
    }

    public static void main(String args[])
        throws Exception
    {
        for(int i = 0; i < args.length; i++)
            print(Class.forName(args[i]));

    }
}
