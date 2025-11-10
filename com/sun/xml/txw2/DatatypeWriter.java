// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DatatypeWriter.java

package com.sun.xml.txw2;

import java.util.*;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.txw2:
//            NamespaceResolver

public interface DatatypeWriter
{

    public abstract Class getType();

    public abstract void print(Object obj, NamespaceResolver namespaceresolver, StringBuilder stringbuilder);

    public static final List BUILTIN = Collections.unmodifiableList(new AbstractList() {

        public DatatypeWriter get(int n)
        {
            return BUILTIN_ARRAY[n];
        }

        public int size()
        {
            return BUILTIN_ARRAY.length;
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        private DatatypeWriter BUILTIN_ARRAY[] = {
            new DatatypeWriter() {

                public Class getType()
                {
                    return java/lang/String;
                }

                public void print(String s, NamespaceResolver resolver, StringBuilder buf)
                {
                    buf.append(s);
                }

                public volatile void print(Object obj, NamespaceResolver namespaceresolver, StringBuilder stringbuilder)
                {
                    print((String)obj, namespaceresolver, stringbuilder);
                }

                final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                    }
            }
, new DatatypeWriter() {

                public Class getType()
                {
                    return java/lang/Integer;
                }

                public void print(Integer i, NamespaceResolver resolver, StringBuilder buf)
                {
                    buf.append(i);
                }

                public volatile void print(Object obj, NamespaceResolver namespaceresolver, StringBuilder stringbuilder)
                {
                    print((Integer)obj, namespaceresolver, stringbuilder);
                }

                final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                    }
            }
, new DatatypeWriter() {

                public Class getType()
                {
                    return java/lang/Float;
                }

                public void print(Float f, NamespaceResolver resolver, StringBuilder buf)
                {
                    buf.append(f);
                }

                public volatile void print(Object obj, NamespaceResolver namespaceresolver, StringBuilder stringbuilder)
                {
                    print((Float)obj, namespaceresolver, stringbuilder);
                }

                final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                    }
            }
, new DatatypeWriter() {

                public Class getType()
                {
                    return java/lang/Double;
                }

                public void print(Double d, NamespaceResolver resolver, StringBuilder buf)
                {
                    buf.append(d);
                }

                public volatile void print(Object obj, NamespaceResolver namespaceresolver, StringBuilder stringbuilder)
                {
                    print((Double)obj, namespaceresolver, stringbuilder);
                }

                final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                    }
            }
, new DatatypeWriter() {

                public Class getType()
                {
                    return javax/xml/namespace/QName;
                }

                public void print(QName qn, NamespaceResolver resolver, StringBuilder buf)
                {
                    String p = resolver.getPrefix(qn.getNamespaceURI());
                    if(p.length() != 0)
                        buf.append(p).append(':');
                    buf.append(qn.getLocalPart());
                }

                public volatile void print(Object obj, NamespaceResolver namespaceresolver, StringBuilder stringbuilder)
                {
                    print((QName)obj, namespaceresolver, stringbuilder);
                }

                final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                    }
            }

        };

    }
);

}
