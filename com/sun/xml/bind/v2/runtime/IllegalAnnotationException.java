// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IllegalAnnotationException.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.v2.model.annotation.Locatable;
import java.lang.annotation.Annotation;
import java.util.*;
import javax.xml.bind.JAXBException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            Location

public class IllegalAnnotationException extends JAXBException
{

    public IllegalAnnotationException(String message, Locatable src)
    {
        super(message);
        pos = build(new Locatable[] {
            src
        });
    }

    public IllegalAnnotationException(String message, Annotation src)
    {
        this(message, cast(src));
    }

    public IllegalAnnotationException(String message, Locatable src1, Locatable src2)
    {
        super(message);
        pos = build(new Locatable[] {
            src1, src2
        });
    }

    public IllegalAnnotationException(String message, Annotation src1, Annotation src2)
    {
        this(message, cast(src1), cast(src2));
    }

    public IllegalAnnotationException(String message, Annotation src1, Locatable src2)
    {
        this(message, cast(src1), src2);
    }

    public IllegalAnnotationException(String message, Throwable cause, Locatable src)
    {
        super(message, cause);
        pos = build(new Locatable[] {
            src
        });
    }

    private static Locatable cast(Annotation a)
    {
        if(a instanceof Locatable)
            return (Locatable)a;
        else
            return null;
    }

    private transient List build(Locatable srcs[])
    {
        List r = new ArrayList();
        Locatable alocatable[] = srcs;
        int i = alocatable.length;
        for(int j = 0; j < i; j++)
        {
            Locatable l = alocatable[j];
            if(l == null)
                continue;
            List ll = convert(l);
            if(ll != null && !ll.isEmpty())
                r.add(ll);
        }

        return Collections.unmodifiableList(r);
    }

    private List convert(Locatable src)
    {
        if(src == null)
            return null;
        List r = new ArrayList();
        for(; src != null; src = src.getUpstream())
            r.add(src.getLocation());

        return Collections.unmodifiableList(r);
    }

    public List getSourcePos()
    {
        return pos;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder(getMessage());
        for(Iterator iterator = pos.iterator(); iterator.hasNext();)
        {
            List locs = (List)iterator.next();
            sb.append("\n\tthis problem is related to the following location:");
            Iterator iterator1 = locs.iterator();
            while(iterator1.hasNext()) 
            {
                Location loc = (Location)iterator1.next();
                sb.append("\n\t\tat ").append(loc.toString());
            }
        }

        return sb.toString();
    }

    private final List pos;
    private static final long serialVersionUID = 1L;
}
