// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RewriterUtils.java

package org.jf.dexlib2.rewriter;

import java.util.*;
import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.iface.reference.TypeReference;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter

public class RewriterUtils
{

    public RewriterUtils()
    {
    }

    public static Object rewriteNullable(Rewriter rewriter, Object value)
    {
        return value != null ? rewriter.rewrite(value) : null;
    }

    public static Set rewriteSet(final Rewriter rewriter, final Set set)
    {
        return new AbstractSet() {

            public Iterator iterator()
            {
                final Iterator iterator = set.iterator();
                return new Iterator() {

                    public boolean hasNext()
                    {
                        return iterator.hasNext();
                    }

                    public Object next()
                    {
                        return RewriterUtils.rewriteNullable(rewriter, iterator.next());
                    }

                    public void remove()
                    {
                        iterator.remove();
                    }

                    final Iterator val$iterator;
                    final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        iterator = iterator1;
                        super();
                    }
                }
;
            }

            public int size()
            {
                return set.size();
            }

            final Set val$set;
            final Rewriter val$rewriter;

            
            {
                set = set1;
                rewriter = rewriter1;
                super();
            }
        }
;
    }

    public static List rewriteList(final Rewriter rewriter, final List list)
    {
        return new AbstractList() {

            public Object get(int i)
            {
                return RewriterUtils.rewriteNullable(rewriter, list.get(i));
            }

            public int size()
            {
                return list.size();
            }

            final Rewriter val$rewriter;
            final List val$list;

            
            {
                rewriter = rewriter1;
                list = list1;
                super();
            }
        }
;
    }

    public static Iterable rewriteIterable(final Rewriter rewriter, final Iterable iterable)
    {
        return new Iterable() {

            public Iterator iterator()
            {
                final Iterator iterator = iterable.iterator();
                return new Iterator() {

                    public boolean hasNext()
                    {
                        return iterator.hasNext();
                    }

                    public Object next()
                    {
                        return RewriterUtils.rewriteNullable(rewriter, iterator.next());
                    }

                    public void remove()
                    {
                        iterator.remove();
                    }

                    final Iterator val$iterator;
                    final _cls3 this$0;

                    
                    {
                        this.this$0 = _cls3.this;
                        iterator = iterator1;
                        super();
                    }
                }
;
            }

            final Iterable val$iterable;
            final Rewriter val$rewriter;

            
            {
                iterable = iterable1;
                rewriter = rewriter1;
                super();
            }
        }
;
    }

    public static TypeReference rewriteTypeReference(final Rewriter typeRewriter, final TypeReference typeReference)
    {
        return new BaseTypeReference() {

            public String getType()
            {
                return (String)typeRewriter.rewrite(typeReference.getType());
            }

            final Rewriter val$typeRewriter;
            final TypeReference val$typeReference;

            
            {
                typeRewriter = rewriter;
                typeReference = typereference;
                super();
            }
        }
;
    }
}
