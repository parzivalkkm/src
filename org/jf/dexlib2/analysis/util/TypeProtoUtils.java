// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeProtoUtils.java

package org.jf.dexlib2.analysis.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jf.dexlib2.analysis.*;

public class TypeProtoUtils
{

    public TypeProtoUtils()
    {
    }

    public static Iterable getSuperclassChain(final TypeProto typeProto)
    {
        return new Iterable() {

            public Iterator iterator()
            {
                return new Iterator() {

                    public boolean hasNext()
                    {
                        return type != null;
                    }

                    public TypeProto next()
                    {
                        TypeProto type = this.type;
                        if(type == null)
                        {
                            throw new NoSuchElementException();
                        } else
                        {
                            this.type = TypeProtoUtils.getSuperclassAsTypeProto(type);
                            return type;
                        }
                    }

                    public void remove()
                    {
                        throw new UnsupportedOperationException();
                    }

                    public volatile Object next()
                    {
                        return next();
                    }

                    private TypeProto type;
                    final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                        type = TypeProtoUtils.getSuperclassAsTypeProto(typeProto);
                    }
                }
;
            }

            final TypeProto val$typeProto;

            
            {
                typeProto = typeproto;
                super();
            }
        }
;
    }

    public static TypeProto getSuperclassAsTypeProto(TypeProto type)
    {
        try
        {
            String next = type.getSuperclass();
            if(next != null)
                return type.getClassPath().getClass(next);
        }
        catch(UnresolvedClassException ex)
        {
            return type.getClassPath().getUnknownClass();
        }
        return null;
    }

    public static boolean extendsFrom(TypeProto candidate, String possibleSuper)
    {
        if(candidate.getType().equals(possibleSuper))
            return true;
        for(Iterator iterator = getSuperclassChain(candidate).iterator(); iterator.hasNext();)
        {
            TypeProto superProto = (TypeProto)iterator.next();
            if(superProto.getType().equals(possibleSuper))
                return true;
        }

        return false;
    }
}
