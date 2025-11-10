// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KeyDescription.java

package org.jfree.xml.generator.model;


// Referenced classes of package org.jfree.xml.generator.model:
//            TypeInfo, Comments

public class KeyDescription
{

    public KeyDescription(TypeInfo parameters[])
    {
        this.parameters = parameters;
    }

    public TypeInfo[] getParameters()
    {
        return parameters;
    }

    public Comments getComments()
    {
        return comments;
    }

    public void setComments(Comments comments)
    {
        this.comments = comments;
    }

    private TypeInfo parameters[];
    private Comments comments;
}
