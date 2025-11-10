// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tree.java

package com.sun.xml.bind.v2.schemagen;

import com.sun.xml.bind.v2.schemagen.xmlschema.ContentModelContainer;
import com.sun.xml.bind.v2.schemagen.xmlschema.Occurs;
import com.sun.xml.bind.v2.schemagen.xmlschema.Particle;
import com.sun.xml.bind.v2.schemagen.xmlschema.TypeDefParticle;
import java.util.*;

// Referenced classes of package com.sun.xml.bind.v2.schemagen:
//            GroupKind

abstract class Tree
{
    private static final class Group extends Tree
    {

        boolean canBeTopLevel()
        {
            return true;
        }

        boolean isNullable()
        {
            if(kind == GroupKind.CHOICE)
            {
                Tree atree[] = children;
                int i = atree.length;
                for(int k = 0; k < i; k++)
                {
                    Tree t = atree[k];
                    if(t.isNullable())
                        return true;
                }

                return false;
            }
            Tree atree1[] = children;
            int j = atree1.length;
            for(int l = 0; l < j; l++)
            {
                Tree t = atree1[l];
                if(!t.isNullable())
                    return false;
            }

            return true;
        }

        protected void write(ContentModelContainer parent, boolean isOptional, boolean repeated)
        {
            Particle c = kind.write(parent);
            writeOccurs(c, isOptional, repeated);
            Tree atree[] = children;
            int i = atree.length;
            for(int j = 0; j < i; j++)
            {
                Tree child = atree[j];
                child.write(c, false, false);
            }

        }

        private final GroupKind kind;
        private final Tree children[];



        private transient Group(GroupKind kind, Tree children[])
        {
            this.kind = kind;
            this.children = children;
        }

    }

    private static final class Repeated extends Tree
    {

        boolean isNullable()
        {
            return body.isNullable();
        }

        Tree makeRepeated(boolean really)
        {
            return this;
        }

        protected void write(ContentModelContainer parent, boolean isOptional, boolean repeated)
        {
            body.write(parent, isOptional, true);
        }

        private final Tree body;

        private Repeated(Tree body)
        {
            this.body = body;
        }

    }

    private static final class Optional extends Tree
    {

        boolean isNullable()
        {
            return true;
        }

        Tree makeOptional(boolean really)
        {
            return this;
        }

        protected void write(ContentModelContainer parent, boolean isOptional, boolean repeated)
        {
            body.write(parent, true, repeated);
        }

        private final Tree body;

        private Optional(Tree body)
        {
            this.body = body;
        }

    }

    static abstract class Term extends Tree
    {

        boolean isNullable()
        {
            return false;
        }

        Term()
        {
        }
    }


    Tree()
    {
    }

    Tree makeOptional(boolean really)
    {
        return ((Tree) (really ? new Optional(this) : this));
    }

    Tree makeRepeated(boolean really)
    {
        return ((Tree) (really ? new Repeated(this) : this));
    }

    static Tree makeGroup(GroupKind kind, List children)
    {
        if(children.size() == 1)
            return (Tree)children.get(0);
        List normalizedChildren = new ArrayList(children.size());
        Iterator iterator = children.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Tree t = (Tree)iterator.next();
            if(t instanceof Group)
            {
                Group g = (Group)t;
                if(g.kind == kind)
                {
                    normalizedChildren.addAll(Arrays.asList(g.children));
                    continue;
                }
            }
            normalizedChildren.add(t);
        } while(true);
        return new Group(kind, (Tree[])normalizedChildren.toArray(new Tree[normalizedChildren.size()]));
    }

    abstract boolean isNullable();

    boolean canBeTopLevel()
    {
        return false;
    }

    protected abstract void write(ContentModelContainer contentmodelcontainer, boolean flag, boolean flag1);

    protected void write(TypeDefParticle ct)
    {
        if(canBeTopLevel())
            write((ContentModelContainer)ct._cast(com/sun/xml/bind/v2/schemagen/xmlschema/ContentModelContainer), false, false);
        else
            (new Group(GroupKind.SEQUENCE, new Tree[] {
                this
            })).write(ct);
    }

    protected final void writeOccurs(Occurs o, boolean isOptional, boolean repeated)
    {
        if(isOptional)
            o.minOccurs(0);
        if(repeated)
            o.maxOccurs("unbounded");
    }
}
