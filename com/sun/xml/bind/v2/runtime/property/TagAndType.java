// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TagAndType.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.v2.runtime.JaxBeanInfo;
import com.sun.xml.bind.v2.runtime.Name;

class TagAndType
{

    TagAndType(Name tagName, JaxBeanInfo beanInfo)
    {
        this.tagName = tagName;
        this.beanInfo = beanInfo;
    }

    final Name tagName;
    final JaxBeanInfo beanInfo;
}
