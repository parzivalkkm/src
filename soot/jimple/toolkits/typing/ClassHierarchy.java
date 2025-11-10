// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassHierarchy.java

package soot.jimple.toolkits.typing;

import java.util.*;
import soot.*;
import soot.options.Options;

// Referenced classes of package soot.jimple.toolkits.typing:
//            InternalTypingException, TypeNode

public class ClassHierarchy
{
    private static class ConstructorChooser extends TypeSwitch
    {

        public TypeNode typeNode(int id, Type type, ClassHierarchy hierarchy)
        {
            if(type == null || hierarchy == null)
            {
                throw new InternalTypingException();
            } else
            {
                this.id = id;
                this.hierarchy = hierarchy;
                type.apply(this);
                return (TypeNode)getResult();
            }
        }

        public void caseRefType(RefType type)
        {
            setResult(new TypeNode(id, type, hierarchy));
        }

        public void caseArrayType(ArrayType type)
        {
            setResult(new TypeNode(id, type, hierarchy));
        }

        public void defaultCase(Type type)
        {
            setResult(new TypeNode(id, type, hierarchy));
        }

        private int id;
        private ClassHierarchy hierarchy;

        private ConstructorChooser()
        {
        }

    }

    private static class ToInt extends TypeSwitch
    {

        public Type toInt(Type type)
        {
            type.apply(this);
            return (Type)getResult();
        }

        public void caseBooleanType(BooleanType type)
        {
            setResult(intType);
        }

        public void caseByteType(ByteType type)
        {
            setResult(intType);
        }

        public void caseShortType(ShortType type)
        {
            setResult(intType);
        }

        public void caseCharType(CharType type)
        {
            setResult(intType);
        }

        public void defaultCase(Type type)
        {
            setResult(type);
        }

        private final Type intType;

        private ToInt()
        {
            intType = IntType.v();
        }

    }


    private ClassHierarchy(Scene scene)
    {
        if(scene == null)
            throw new InternalTypingException();
        G.v().ClassHierarchy_classHierarchyMap.put(scene, this);
        if(!Options.v().j2me() && Options.v().src_prec() != 7)
        {
            CLONEABLE = typeNode(RefType.v("java.lang.Cloneable"));
            SERIALIZABLE = typeNode(RefType.v("java.io.Serializable"));
        } else
        {
            CLONEABLE = null;
            SERIALIZABLE = null;
        }
    }

    public static ClassHierarchy classHierarchy(Scene scene)
    {
        if(scene == null)
            throw new InternalTypingException();
        ClassHierarchy classHierarchy = (ClassHierarchy)G.v().ClassHierarchy_classHierarchyMap.get(scene);
        if(classHierarchy == null)
            classHierarchy = new ClassHierarchy(scene);
        return classHierarchy;
    }

    public TypeNode typeNode(Type type)
    {
        if(type == null)
            throw new InternalTypingException();
        type = transform.toInt(type);
        TypeNode typeNode = (TypeNode)typeNodeMap.get(type);
        if(typeNode == null)
        {
            int id = typeNodeList.size();
            typeNodeList.add(null);
            typeNode = make.typeNode(id, type, this);
            typeNodeList.set(id, typeNode);
            typeNodeMap.put(type, typeNode);
        }
        return typeNode;
    }

    public String toString()
    {
        StringBuilder s = new StringBuilder("ClassHierarchy:{");
        boolean colon = false;
        TypeNode typeNode;
        for(Iterator iterator = typeNodeList.iterator(); iterator.hasNext(); s.append(typeNode))
        {
            typeNode = (TypeNode)iterator.next();
            if(colon)
                s.append(',');
            else
                colon = true;
        }

        s.append('}');
        return s.toString();
    }

    public final TypeNode OBJECT = typeNode(Scene.v().getObjectType());
    public final TypeNode CLONEABLE;
    public final TypeNode SERIALIZABLE;
    public final TypeNode NULL = typeNode(NullType.v());
    public final TypeNode INT = typeNode(IntType.v());
    private final List typeNodeList = new ArrayList();
    private final HashMap typeNodeMap = new HashMap();
    private final ToInt transform = new ToInt();
    private final ConstructorChooser make = new ConstructorChooser();
}
