// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeNode.java

package soot.jimple.toolkits.typing;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.util.BitVector;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.typing:
//            InternalTypingException, TypeException, ClassHierarchy, TypeVariable

class TypeNode
{

    public TypeNode(int id, Type type, ClassHierarchy hierarchy)
    {
        parents = Collections.emptyList();
        ancestors = new BitVector(0);
        descendants = new BitVector(0);
        if(type == null || hierarchy == null)
            throw new InternalTypingException();
        if(!(type instanceof PrimType) && !(type instanceof RefType) && !(type instanceof ArrayType) && !(type instanceof NullType))
        {
            logger.debug((new StringBuilder()).append("Unhandled type: ").append(type).toString());
            throw new InternalTypingException();
        } else
        {
            this.id = id;
            this.type = type;
            this.hierarchy = hierarchy;
            return;
        }
    }

    public TypeNode(int id, RefType type, ClassHierarchy hierarchy)
    {
        this(id, ((Type) (type)), hierarchy);
        SootClass sClass = type.getSootClass();
        if(sClass == null)
            throw new RuntimeException((new StringBuilder()).append("Oops, forgot to load ").append(type).toString());
        if(sClass.isPhantomClass())
            throw new RuntimeException((new StringBuilder()).append("Jimplification requires ").append(sClass).append(", but it is a phantom ref.").toString());
        List plist = new LinkedList();
        SootClass superclass = sClass.getSuperclassUnsafe();
        if(superclass != null && !sClass.getName().equals(Scene.v().getObjectType().toString()))
        {
            TypeNode parent = hierarchy.typeNode(RefType.v(sClass.getSuperclass().getName()));
            plist.add(parent);
            parentClass = parent;
        }
        TypeNode parent;
        for(Iterator i = sClass.getInterfaces().iterator(); i.hasNext(); plist.add(parent))
            parent = hierarchy.typeNode(RefType.v(((SootClass)i.next()).getName()));

        parents = Collections.unmodifiableList(plist);
        descendants.set(hierarchy.NULL.id);
        hierarchy.NULL.ancestors.set(id);
        TypeNode parent;
        for(Iterator parentIt = parents.iterator(); parentIt.hasNext(); parent.fixDescendants(id))
        {
            parent = (TypeNode)parentIt.next();
            ancestors.set(parent.id);
            ancestors.or(parent.ancestors);
        }

    }

    public TypeNode(int id, ArrayType type, ClassHierarchy hierarchy)
    {
        this(id, ((Type) (type)), hierarchy);
        if(type.numDimensions < 1)
            throw new InternalTypingException();
        if(type.numDimensions == 1)
            element = hierarchy.typeNode(type.baseType);
        else
            element = hierarchy.typeNode(ArrayType.v(type.baseType, type.numDimensions - 1));
        if(element != hierarchy.INT)
        {
            if(element.array != null)
                throw new InternalTypingException();
            element.array = this;
        }
        List plist = new LinkedList();
        if(type.baseType instanceof RefType)
        {
            RefType baseType = (RefType)type.baseType;
            SootClass sClass = baseType.getSootClass();
            SootClass superClass = sClass.getSuperclassUnsafe();
            if(superClass != null && !superClass.getName().equals(Scene.v().getObjectType().toString()))
            {
                TypeNode parent = hierarchy.typeNode(ArrayType.v(RefType.v(sClass.getSuperclass().getName()), type.numDimensions));
                plist.add(parent);
                parentClass = parent;
            } else
            if(type.numDimensions == 1)
            {
                plist.add(hierarchy.OBJECT);
                if(!Options.v().j2me())
                {
                    plist.add(hierarchy.CLONEABLE);
                    plist.add(hierarchy.SERIALIZABLE);
                }
                parentClass = hierarchy.OBJECT;
            } else
            {
                plist.add(hierarchy.typeNode(ArrayType.v(hierarchy.OBJECT.type(), type.numDimensions - 1)));
                if(!Options.v().j2me())
                {
                    plist.add(hierarchy.typeNode(ArrayType.v(hierarchy.CLONEABLE.type(), type.numDimensions - 1)));
                    plist.add(hierarchy.typeNode(ArrayType.v(hierarchy.SERIALIZABLE.type(), type.numDimensions - 1)));
                }
                parentClass = hierarchy.typeNode(ArrayType.v(hierarchy.OBJECT.type(), type.numDimensions - 1));
            }
            TypeNode parent;
            for(Iterator i = sClass.getInterfaces().iterator(); i.hasNext(); plist.add(parent))
                parent = hierarchy.typeNode(ArrayType.v(RefType.v(((SootClass)i.next()).getName()), type.numDimensions));

        } else
        if(type.numDimensions == 1)
        {
            plist.add(hierarchy.OBJECT);
            if(!Options.v().j2me())
            {
                plist.add(hierarchy.CLONEABLE);
                plist.add(hierarchy.SERIALIZABLE);
            }
            parentClass = hierarchy.OBJECT;
        } else
        {
            plist.add(hierarchy.typeNode(ArrayType.v(hierarchy.OBJECT.type(), type.numDimensions - 1)));
            if(!Options.v().j2me())
            {
                plist.add(hierarchy.typeNode(ArrayType.v(hierarchy.CLONEABLE.type(), type.numDimensions - 1)));
                plist.add(hierarchy.typeNode(ArrayType.v(hierarchy.SERIALIZABLE.type(), type.numDimensions - 1)));
            }
            parentClass = hierarchy.typeNode(ArrayType.v(hierarchy.OBJECT.type(), type.numDimensions - 1));
        }
        parents = Collections.unmodifiableList(plist);
        descendants.set(hierarchy.NULL.id);
        hierarchy.NULL.ancestors.set(id);
        TypeNode parent;
        for(Iterator parentIt = parents.iterator(); parentIt.hasNext(); parent.fixDescendants(id))
        {
            parent = (TypeNode)parentIt.next();
            ancestors.set(parent.id);
            ancestors.or(parent.ancestors);
        }

    }

    private void fixDescendants(int id)
    {
        if(descendants.get(id))
            return;
        TypeNode parent;
        for(Iterator parentIt = parents.iterator(); parentIt.hasNext(); parent.fixDescendants(id))
            parent = (TypeNode)parentIt.next();

        descendants.set(id);
    }

    public int id()
    {
        return id;
    }

    public Type type()
    {
        return type;
    }

    public boolean hasAncestor(TypeNode typeNode)
    {
        return ancestors.get(typeNode.id);
    }

    public boolean hasAncestorOrSelf(TypeNode typeNode)
    {
        if(typeNode == this)
            return true;
        else
            return ancestors.get(typeNode.id);
    }

    public boolean hasDescendant(TypeNode typeNode)
    {
        return descendants.get(typeNode.id);
    }

    public boolean hasDescendantOrSelf(TypeNode typeNode)
    {
        if(typeNode == this)
            return true;
        else
            return descendants.get(typeNode.id);
    }

    public List parents()
    {
        return parents;
    }

    public TypeNode parentClass()
    {
        return parentClass;
    }

    public String toString()
    {
        return (new StringBuilder()).append(type.toString()).append("(").append(id).append(")").toString();
    }

    public TypeNode lca(TypeNode type)
        throws TypeException
    {
        if(type == null)
            throw new InternalTypingException();
        if(type == this)
            return this;
        if(hasAncestor(type))
            return type;
        if(hasDescendant(type))
            return this;
        do
        {
            type = type.parentClass;
            if(type == null)
                try
                {
                    TypeVariable.error("Type Error(12)");
                }
                catch(TypeException e)
                {
                    throw e;
                }
        } while(!hasAncestor(type));
        return type;
    }

    public TypeNode lcaIfUnique(TypeNode type)
        throws TypeException
    {
        TypeNode initial = type;
        if(type == null)
            throw new InternalTypingException();
        if(type == this)
            return this;
        if(hasAncestor(type))
            return type;
        if(hasDescendant(type))
            return this;
        do
            if(type.parents.size() == 1)
                type = (TypeNode)type.parents.get(0);
            else
                return null;
        while(!hasAncestor(type));
        return type;
    }

    public boolean hasElement()
    {
        return element != null;
    }

    public TypeNode element()
    {
        if(element == null)
            throw new InternalTypingException();
        else
            return element;
    }

    public TypeNode array()
    {
        if(array != null)
            return array;
        if(type instanceof ArrayType)
        {
            ArrayType atype = (ArrayType)type;
            array = hierarchy.typeNode(ArrayType.v(atype.baseType, atype.numDimensions + 1));
            return array;
        }
        if((type instanceof PrimType) || (type instanceof RefType))
        {
            array = hierarchy.typeNode(ArrayType.v(type, 1));
            return array;
        } else
        {
            throw new InternalTypingException();
        }
    }

    public boolean isNull()
    {
        return type instanceof NullType;
    }

    public boolean isClass()
    {
        return (type instanceof ArrayType) || (type instanceof NullType) || (type instanceof RefType) && !((RefType)type).getSootClass().isInterface();
    }

    public boolean isClassOrInterface()
    {
        return (type instanceof ArrayType) || (type instanceof NullType) || (type instanceof RefType);
    }

    public boolean isArray()
    {
        return (type instanceof ArrayType) || (type instanceof NullType);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/TypeNode);
    private static final boolean DEBUG = false;
    private final int id;
    private final Type type;
    private final ClassHierarchy hierarchy;
    private TypeNode parentClass;
    private TypeNode element;
    private TypeNode array;
    private List parents;
    private final BitVector ancestors;
    private final BitVector descendants;

}
