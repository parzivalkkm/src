// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Signatures.java

package soot.JastAddJ;

import java.util.ArrayList;
import java.util.Collection;

// Referenced classes of package soot.JastAddJ:
//            List, TypeAccess, TypeVariable, Modifiers, 
//            BytecodeTypeAccess, ParTypeAccess, Wildcard, WildcardExtends, 
//            WildcardSuper, ArrayTypeAccess, PrimitiveTypeAccess, Access

public class Signatures
{
    public static class MethodSignature extends Signatures
    {

        void methodTypeSignature()
        {
            if(next("<"))
                formalTypeParameters();
            eat("(");
            for(; !next(")"); parameterTypes.add(typeSignature()));
            eat(")");
            returnType = parseReturnType();
            for(; !eof(); exceptionList.add(throwsSignature()));
        }

        Access parseReturnType()
        {
            if(next("V"))
            {
                eat("V");
                return new PrimitiveTypeAccess("void");
            } else
            {
                return typeSignature();
            }
        }

        Access throwsSignature()
        {
            eat("^");
            if(next("L"))
                return classTypeSignature();
            else
                return typeVariableSignature();
        }

        public boolean hasFormalTypeParameters()
        {
            return typeParameters != null;
        }

        public List typeParameters()
        {
            return typeParameters;
        }

        public Collection parameterTypes()
        {
            return parameterTypes;
        }

        public List exceptionList()
        {
            return exceptionList;
        }

        public boolean hasExceptionList()
        {
            return exceptionList.getNumChildNoTransform() != 0;
        }

        public boolean hasReturnType()
        {
            return returnType != null;
        }

        public Access returnType()
        {
            return returnType;
        }

        protected Collection parameterTypes;
        protected List exceptionList;
        protected Access returnType;

        public MethodSignature(String s)
        {
            super(s);
            parameterTypes = new ArrayList();
            exceptionList = new List();
            returnType = null;
            methodTypeSignature();
        }
    }

    public static class FieldSignature extends Signatures
    {

        Access fieldTypeAccess()
        {
            return fieldTypeAccess;
        }

        private Access fieldTypeAccess;

        public FieldSignature(String s)
        {
            super(s);
            fieldTypeAccess = fieldTypeSignature();
        }
    }

    public static class ClassSignature extends Signatures
    {

        void classSignature()
        {
            if(next("<"))
                formalTypeParameters();
            superclassSignature = parseSuperclassSignature();
            for(; !eof(); superinterfaceSignature.add(parseSuperinterfaceSignature()));
        }

        public boolean hasFormalTypeParameters()
        {
            return typeParameters != null;
        }

        public List typeParameters()
        {
            return typeParameters;
        }

        public boolean hasSuperclassSignature()
        {
            return superclassSignature != null;
        }

        public Access superclassSignature()
        {
            return superclassSignature;
        }

        public boolean hasSuperinterfaceSignature()
        {
            return superinterfaceSignature.getNumChildNoTransform() != 0;
        }

        public List superinterfaceSignature()
        {
            return superinterfaceSignature;
        }

        Access parseSuperclassSignature()
        {
            return classTypeSignature();
        }

        Access parseSuperinterfaceSignature()
        {
            return classTypeSignature();
        }

        protected Access superclassSignature;
        protected List superinterfaceSignature;

        public ClassSignature(String s)
        {
            super(s);
            superinterfaceSignature = new List();
            classSignature();
        }
    }


    public Signatures(String s)
    {
        data = s;
        pos = 0;
    }

    public boolean next(String s)
    {
        for(int i = 0; i < s.length(); i++)
            if(data.charAt(pos + i) != s.charAt(i))
                return false;

        return true;
    }

    public void eat(String s)
    {
        for(int i = 0; i < s.length(); i++)
            if(data.charAt(pos + i) != s.charAt(i))
                error(s);

        pos += s.length();
    }

    public void error(String s)
    {
        throw new Error((new StringBuilder()).append("Expected ").append(s).append(" but found ").append(data.substring(pos)).toString());
    }

    public String identifier()
    {
        int i;
        for(i = pos; Character.isJavaIdentifierPart(data.charAt(i)); i++);
        String result = data.substring(pos, i);
        pos = i;
        return result;
    }

    public boolean eof()
    {
        return pos == data.length();
    }

    void formalTypeParameters()
    {
        eat("<");
        typeParameters = new List();
        do
            typeParameters.add(formalTypeParameter());
        while(!next(">"));
        eat(">");
    }

    TypeVariable formalTypeParameter()
    {
        String id = identifier();
        List bounds = new List();
        Access classBound = classBound();
        if(classBound != null)
            bounds.add(classBound);
        for(; next(":"); bounds.add(interfaceBound()));
        if(bounds.getNumChildNoTransform() == 0)
            bounds.add(new TypeAccess("java.lang", "Object"));
        return new TypeVariable(new Modifiers(new List()), id, new List(), bounds);
    }

    Access classBound()
    {
        eat(":");
        if(nextIsFieldTypeSignature())
            return fieldTypeSignature();
        else
            return null;
    }

    Access interfaceBound()
    {
        eat(":");
        return fieldTypeSignature();
    }

    Access fieldTypeSignature()
    {
        if(next("L"))
            return classTypeSignature();
        if(next("["))
            return arrayTypeSignature();
        if(next("T"))
        {
            return typeVariableSignature();
        } else
        {
            error("L or [ or T");
            return null;
        }
    }

    boolean nextIsFieldTypeSignature()
    {
        return next("L") || next("[") || next("T");
    }

    Access classTypeSignature()
    {
        eat("L");
        StringBuffer packageName = new StringBuffer();
        String typeName;
        for(typeName = identifier(); next("/"); typeName = identifier())
        {
            eat("/");
            if(packageName.length() != 0)
                packageName.append(".");
            packageName.append(typeName);
        }

        Access a = ((Access) (typeName.indexOf('$') != -1 ? ((Access) (new BytecodeTypeAccess(packageName.toString(), typeName))) : ((Access) (new TypeAccess(packageName.toString(), typeName)))));
        if(next("<"))
            a = new ParTypeAccess(a, typeArguments());
        while(next(".")) 
            a = a.qualifiesAccess(classTypeSignatureSuffix());
        eat(";");
        return a;
    }

    Access classTypeSignatureSuffix()
    {
        eat(".");
        String id = identifier();
        Access a = ((Access) (id.indexOf('$') != -1 ? ((Access) (new BytecodeTypeAccess("", id))) : ((Access) (new TypeAccess(id)))));
        if(next("<"))
            a = new ParTypeAccess(a, typeArguments());
        return a;
    }

    Access typeVariableSignature()
    {
        eat("T");
        String id = identifier();
        eat(";");
        return new TypeAccess(id);
    }

    List typeArguments()
    {
        eat("<");
        List list = new List();
        do
            list.add(typeArgument());
        while(!next(">"));
        eat(">");
        return list;
    }

    Access typeArgument()
    {
        if(next("*"))
        {
            eat("*");
            return new Wildcard();
        }
        if(next("+"))
        {
            eat("+");
            return new WildcardExtends(fieldTypeSignature());
        }
        if(next("-"))
        {
            eat("-");
            return new WildcardSuper(fieldTypeSignature());
        } else
        {
            return fieldTypeSignature();
        }
    }

    Access arrayTypeSignature()
    {
        eat("[");
        return new ArrayTypeAccess(typeSignature());
    }

    Access typeSignature()
    {
        if(nextIsFieldTypeSignature())
            return fieldTypeSignature();
        else
            return baseType();
    }

    Access baseType()
    {
        if(next("B"))
        {
            eat("B");
            return new PrimitiveTypeAccess("byte");
        }
        if(next("C"))
        {
            eat("C");
            return new PrimitiveTypeAccess("char");
        }
        if(next("D"))
        {
            eat("D");
            return new PrimitiveTypeAccess("double");
        }
        if(next("F"))
        {
            eat("F");
            return new PrimitiveTypeAccess("float");
        }
        if(next("I"))
        {
            eat("I");
            return new PrimitiveTypeAccess("int");
        }
        if(next("J"))
        {
            eat("J");
            return new PrimitiveTypeAccess("long");
        }
        if(next("S"))
        {
            eat("S");
            return new PrimitiveTypeAccess("short");
        }
        if(next("Z"))
        {
            eat("Z");
            return new PrimitiveTypeAccess("boolean");
        } else
        {
            error("baseType");
            return null;
        }
    }

    String data;
    int pos;
    protected List typeParameters;
}
