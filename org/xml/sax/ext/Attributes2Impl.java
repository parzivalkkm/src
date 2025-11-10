// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.ext;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.AttributesImpl;

// Referenced classes of package org.xml.sax.ext:
//            Attributes2

public class Attributes2Impl extends AttributesImpl
    implements Attributes2
{

    public Attributes2Impl()
    {
    }

    public Attributes2Impl(Attributes attributes)
    {
        super(attributes);
    }

    public boolean isDeclared(int i)
    {
        if(i < 0 || i >= getLength())
            throw new ArrayIndexOutOfBoundsException("No attribute at index: " + i);
        else
            return declared[i];
    }

    public boolean isDeclared(String s, String s1)
    {
        int i = getIndex(s, s1);
        if(i < 0)
            throw new IllegalArgumentException("No such attribute: local=" + s1 + ", namespace=" + s);
        else
            return declared[i];
    }

    public boolean isDeclared(String s)
    {
        int i = getIndex(s);
        if(i < 0)
            throw new IllegalArgumentException("No such attribute: " + s);
        else
            return declared[i];
    }

    public boolean isSpecified(int i)
    {
        if(i < 0 || i >= getLength())
            throw new ArrayIndexOutOfBoundsException("No attribute at index: " + i);
        else
            return specified[i];
    }

    public boolean isSpecified(String s, String s1)
    {
        int i = getIndex(s, s1);
        if(i < 0)
            throw new IllegalArgumentException("No such attribute: local=" + s1 + ", namespace=" + s);
        else
            return specified[i];
    }

    public boolean isSpecified(String s)
    {
        int i = getIndex(s);
        if(i < 0)
            throw new IllegalArgumentException("No such attribute: " + s);
        else
            return specified[i];
    }

    public void setAttributes(Attributes attributes)
    {
        int i = attributes.getLength();
        super.setAttributes(attributes);
        declared = new boolean[i];
        specified = new boolean[i];
        if(attributes instanceof Attributes2)
        {
            Attributes2 attributes2 = (Attributes2)attributes;
            for(int k = 0; k < i; k++)
            {
                declared[k] = attributes2.isDeclared(k);
                specified[k] = attributes2.isSpecified(k);
            }

        } else
        {
            for(int j = 0; j < i; j++)
            {
                declared[j] = !"CDATA".equals(attributes.getType(j));
                specified[j] = true;
            }

        }
    }

    public void addAttribute(String s, String s1, String s2, String s3, String s4)
    {
        super.addAttribute(s, s1, s2, s3, s4);
        int i = getLength();
        if(i < specified.length)
        {
            boolean aflag[] = new boolean[i];
            System.arraycopy(declared, 0, aflag, 0, declared.length);
            declared = aflag;
            aflag = new boolean[i];
            System.arraycopy(specified, 0, aflag, 0, specified.length);
            specified = aflag;
        }
        specified[i - 1] = true;
        declared[i - 1] = !"CDATA".equals(s3);
    }

    public void removeAttribute(int i)
    {
        int j = getLength() - 1;
        super.removeAttribute(i);
        if(i != j)
        {
            System.arraycopy(declared, i + 1, declared, i, j - i);
            System.arraycopy(specified, i + 1, specified, i, j - i);
        }
    }

    public void setDeclared(int i, boolean flag)
    {
        if(i < 0 || i >= getLength())
        {
            throw new ArrayIndexOutOfBoundsException("No attribute at index: " + i);
        } else
        {
            declared[i] = flag;
            return;
        }
    }

    public void setSpecified(int i, boolean flag)
    {
        if(i < 0 || i >= getLength())
        {
            throw new ArrayIndexOutOfBoundsException("No attribute at index: " + i);
        } else
        {
            specified[i] = flag;
            return;
        }
    }

    private boolean declared[];
    private boolean specified[];
}
