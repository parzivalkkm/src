// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeDescriptor.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            PrimitiveTypeAccess, ArrayTypeAccess, List, ParameterDeclaration, 
//            Modifiers, ParseName, BytecodeParser, Access

public class TypeDescriptor
{

    public TypeDescriptor(BytecodeParser parser, String descriptor)
    {
        p = parser;
        this.descriptor = descriptor;
    }

    public boolean isBoolean()
    {
        return descriptor.charAt(0) == 'Z';
    }

    public Access type()
    {
        return type(descriptor);
    }

    public Access type(String s)
    {
        char c = s.charAt(0);
        switch(c)
        {
        case 66: // 'B'
            return new PrimitiveTypeAccess("byte");

        case 67: // 'C'
            return new PrimitiveTypeAccess("char");

        case 68: // 'D'
            return new PrimitiveTypeAccess("double");

        case 70: // 'F'
            return new PrimitiveTypeAccess("float");

        case 73: // 'I'
            return new PrimitiveTypeAccess("int");

        case 74: // 'J'
            return new PrimitiveTypeAccess("long");

        case 83: // 'S'
            return new PrimitiveTypeAccess("short");

        case 90: // 'Z'
            return new PrimitiveTypeAccess("boolean");

        case 76: // 'L'
            return p.fromClassName(s.substring(1, s.length() - 1));

        case 91: // '['
            return new ArrayTypeAccess(type(s.substring(1)));

        case 86: // 'V'
            return new PrimitiveTypeAccess("void");

        case 69: // 'E'
        case 71: // 'G'
        case 72: // 'H'
        case 75: // 'K'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 84: // 'T'
        case 85: // 'U'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            p.println("Error: unknown type in TypeDescriptor");
            break;
        }
        throw new Error((new StringBuilder()).append("Error: unknown Type in TypeDescriptor: ").append(s).toString());
    }

    public List parameterList()
    {
        List list = new List();
        for(String s = descriptor; !s.equals(""); s = typeList(s, list));
        return list;
    }

    public List parameterListSkipFirst()
    {
        List list = new List();
        String s = descriptor;
        if(!s.equals(""))
            s = typeList(s, new List());
        for(; !s.equals(""); s = typeList(s, list));
        return list;
    }

    public String typeList(String s, List l)
    {
        char c = s.charAt(0);
        switch(c)
        {
        case 66: // 'B'
            l.add(new ParameterDeclaration(new Modifiers(), new PrimitiveTypeAccess("byte"), (new StringBuilder()).append("p").append(l.getNumChildNoTransform()).toString()));
            return s.substring(1);

        case 67: // 'C'
            l.add(new ParameterDeclaration(new Modifiers(), new PrimitiveTypeAccess("char"), (new StringBuilder()).append("p").append(l.getNumChildNoTransform()).toString()));
            return s.substring(1);

        case 68: // 'D'
            l.add(new ParameterDeclaration(new Modifiers(), new PrimitiveTypeAccess("double"), (new StringBuilder()).append("p").append(l.getNumChildNoTransform()).toString()));
            return s.substring(1);

        case 70: // 'F'
            l.add(new ParameterDeclaration(new Modifiers(), new PrimitiveTypeAccess("float"), (new StringBuilder()).append("p").append(l.getNumChildNoTransform()).toString()));
            return s.substring(1);

        case 73: // 'I'
            l.add(new ParameterDeclaration(new Modifiers(), new PrimitiveTypeAccess("int"), (new StringBuilder()).append("p").append(l.getNumChildNoTransform()).toString()));
            return s.substring(1);

        case 74: // 'J'
            l.add(new ParameterDeclaration(new Modifiers(), new PrimitiveTypeAccess("long"), (new StringBuilder()).append("p").append(l.getNumChildNoTransform()).toString()));
            return s.substring(1);

        case 83: // 'S'
            l.add(new ParameterDeclaration(new Modifiers(), new PrimitiveTypeAccess("short"), (new StringBuilder()).append("p").append(l.getNumChildNoTransform()).toString()));
            return s.substring(1);

        case 90: // 'Z'
            l.add(new ParameterDeclaration(new Modifiers(), new PrimitiveTypeAccess("boolean"), (new StringBuilder()).append("p").append(l.getNumChildNoTransform()).toString()));
            return s.substring(1);

        case 76: // 'L'
            int pos = s.indexOf(';');
            String s1 = s.substring(1, pos);
            String s2 = s.substring(pos + 1, s.length());
            l.add(new ParameterDeclaration(new Modifiers(), p.fromClassName(s1), (new StringBuilder()).append("p").append(l.getNumChildNoTransform()).toString()));
            return s2;

        case 91: // '['
            int i;
            for(i = 1; s.charAt(i) == '['; i++);
            ArrayTypeAccess bottom = new ArrayTypeAccess(new ParseName(""));
            ArrayTypeAccess top = bottom;
            for(int j = 0; j < i - 1; j++)
                top = new ArrayTypeAccess(top);

            l.add(new ParameterDeclaration(new Modifiers(), top, (new StringBuilder()).append("p").append(l.getNumChild()).toString()));
            return arrayTypeList(s.substring(i), bottom);

        case 69: // 'E'
        case 71: // 'G'
        case 72: // 'H'
        case 75: // 'K'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            p.println((new StringBuilder()).append("Error: unknown Type \"").append(c).append("\" in TypeDescriptor").toString());
            throw new Error((new StringBuilder()).append("Error: unknown Type in TypeDescriptor: ").append(s).toString());
        }
    }

    public String arrayTypeList(String s, ArrayTypeAccess typeAccess)
    {
        char c = s.charAt(0);
        switch(c)
        {
        case 66: // 'B'
            typeAccess.setAccess(new PrimitiveTypeAccess("byte"));
            return s.substring(1);

        case 67: // 'C'
            typeAccess.setAccess(new PrimitiveTypeAccess("char"));
            return s.substring(1);

        case 68: // 'D'
            typeAccess.setAccess(new PrimitiveTypeAccess("double"));
            return s.substring(1);

        case 70: // 'F'
            typeAccess.setAccess(new PrimitiveTypeAccess("float"));
            return s.substring(1);

        case 73: // 'I'
            typeAccess.setAccess(new PrimitiveTypeAccess("int"));
            return s.substring(1);

        case 74: // 'J'
            typeAccess.setAccess(new PrimitiveTypeAccess("long"));
            return s.substring(1);

        case 83: // 'S'
            typeAccess.setAccess(new PrimitiveTypeAccess("short"));
            return s.substring(1);

        case 90: // 'Z'
            typeAccess.setAccess(new PrimitiveTypeAccess("boolean"));
            return s.substring(1);

        case 76: // 'L'
            int pos = s.indexOf(';');
            String s1 = s.substring(1, pos);
            String s2 = s.substring(pos + 1, s.length());
            typeAccess.setAccess(p.fromClassName(s1));
            return s2;

        case 69: // 'E'
        case 71: // 'G'
        case 72: // 'H'
        case 75: // 'K'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            p.println("Error: unknown Type in TypeDescriptor");
            throw new Error((new StringBuilder()).append("Error: unknown Type in TypeDescriptor: ").append(s).toString());
        }
    }

    private BytecodeParser p;
    private String descriptor;
}
