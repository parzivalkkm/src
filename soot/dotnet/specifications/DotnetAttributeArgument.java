// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotnetAttributeArgument.java

package soot.dotnet.specifications;

import com.google.protobuf.ProtocolStringList;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.dotnet.types.DotnetType;
import soot.tagkit.*;

public class DotnetAttributeArgument
{

    public DotnetAttributeArgument()
    {
    }

    public static AnnotationElem toAnnotationElem(soot.dotnet.proto.ProtoAssemblyAllTypes.AttributeArgumentDefinition arg)
    {
        if(arg.getType().getTypeKind().equals(soot.dotnet.proto.ProtoAssemblyAllTypes.TypeKindDef.ENUM))
            return new AnnotationEnumElem(arg.getType().getFullname(), arg.getValueString(0), arg.getName());
        if(arg.getType().getTypeKind().equals(soot.dotnet.proto.ProtoAssemblyAllTypes.TypeKindDef.ARRAY))
        {
            ArrayList arrElements = new ArrayList();
            String s1 = arg.getType().getFullname();
            byte byte1 = -1;
            switch(s1.hashCode())
            {
            case 1525591216: 
                if(s1.equals("System.String"))
                    byte1 = 0;
                break;

            case -1622769137: 
                if(s1.equals("System.Int32"))
                    byte1 = 1;
                break;

            case 1543027640: 
                if(s1.equals("System.UInt32"))
                    byte1 = 2;
                break;

            case 1515311335: 
                if(s1.equals("System.Single"))
                    byte1 = 3;
                break;

            case 1091618928: 
                if(s1.equals("System.Double"))
                    byte1 = 4;
                break;

            case -822257006: 
                if(s1.equals("System.Decimal"))
                    byte1 = 5;
                break;

            case 1995158377: 
                if(s1.equals("System.Boolean"))
                    byte1 = 6;
                break;

            case -1622769042: 
                if(s1.equals("System.Int64"))
                    byte1 = 7;
                break;

            case 1543027735: 
                if(s1.equals("System.UInt64"))
                    byte1 = 8;
                break;

            case 86002023: 
                if(s1.equals("System.Byte"))
                    byte1 = 9;
                break;

            case -1614837860: 
                if(s1.equals("System.SByte"))
                    byte1 = 10;
                break;

            case 86014901: 
                if(s1.equals("System.Char"))
                    byte1 = 11;
                break;

            case -1622769195: 
                if(s1.equals("System.Int16"))
                    byte1 = 12;
                break;

            case 1543027582: 
                if(s1.equals("System.UInt16"))
                    byte1 = 13;
                break;
            }
            switch(byte1)
            {
            case 0: // '\0'
                String v;
                for(Iterator iterator = arg.getValueStringList().iterator(); iterator.hasNext(); arrElements.add(new AnnotationStringElem(v, arg.getName())))
                    v = (String)iterator.next();

                break;

            case 1: // '\001'
            case 2: // '\002'
                int v;
                for(Iterator iterator1 = arg.getValueInt32List().iterator(); iterator1.hasNext(); arrElements.add(new AnnotationIntElem(v, arg.getName())))
                    v = ((Integer)iterator1.next()).intValue();

                break;

            case 3: // '\003'
                float v;
                for(Iterator iterator2 = arg.getValueFloatList().iterator(); iterator2.hasNext(); arrElements.add(new AnnotationFloatElem(v, arg.getName())))
                    v = ((Float)iterator2.next()).floatValue();

                break;

            case 4: // '\004'
            case 5: // '\005'
                double v;
                for(Iterator iterator3 = arg.getValueDoubleList().iterator(); iterator3.hasNext(); arrElements.add(new AnnotationDoubleElem(v, arg.getName())))
                    v = ((Double)iterator3.next()).doubleValue();

                break;

            case 6: // '\006'
                int v;
                for(Iterator iterator4 = arg.getValueInt32List().iterator(); iterator4.hasNext(); arrElements.add(new AnnotationBooleanElem(v == 1, arg.getName())))
                    v = ((Integer)iterator4.next()).intValue();

                break;

            case 7: // '\007'
            case 8: // '\b'
                long v;
                for(Iterator iterator5 = arg.getValueInt64List().iterator(); iterator5.hasNext(); arrElements.add(new AnnotationLongElem(v, arg.getName())))
                    v = ((Long)iterator5.next()).longValue();

                break;

            case 9: // '\t'
            case 10: // '\n'
                int v;
                for(Iterator iterator6 = arg.getValueInt32List().iterator(); iterator6.hasNext(); arrElements.add(new AnnotationIntElem(Byte.valueOf(Integer.valueOf(v).byteValue()), arg.getName())))
                    v = ((Integer)iterator6.next()).intValue();

                break;

            case 11: // '\013'
                int v;
                for(Iterator iterator7 = arg.getValueInt32List().iterator(); iterator7.hasNext(); arrElements.add(new AnnotationIntElem(Character.valueOf((char)v), arg.getName())))
                    v = ((Integer)iterator7.next()).intValue();

                break;

            case 12: // '\f'
            case 13: // '\r'
                int v;
                for(Iterator iterator8 = arg.getValueInt32List().iterator(); iterator8.hasNext(); arrElements.add(new AnnotationIntElem(Short.valueOf((short)v), arg.getName())))
                    v = ((Integer)iterator8.next()).intValue();

                break;

            default:
                logger.warn((new StringBuilder()).append("No implemented type for array annotation element, type: ").append(arg.getType().getFullname()).toString());
                break;
            }
            return new AnnotationArrayElem(arrElements, arg.getName());
        }
        String s = arg.getType().getFullname();
        byte byte0 = -1;
        switch(s.hashCode())
        {
        case 1525591216: 
            if(s.equals("System.String"))
                byte0 = 0;
            break;

        case -1622769137: 
            if(s.equals("System.Int32"))
                byte0 = 1;
            break;

        case 1515311335: 
            if(s.equals("System.Single"))
                byte0 = 2;
            break;

        case 1091618928: 
            if(s.equals("System.Double"))
                byte0 = 3;
            break;

        case 1995158377: 
            if(s.equals("System.Boolean"))
                byte0 = 4;
            break;

        case -1622769042: 
            if(s.equals("System.Int64"))
                byte0 = 5;
            break;

        case 86538137: 
            if(s.equals("System.Type"))
                byte0 = 6;
            break;

        case 86002023: 
            if(s.equals("System.Byte"))
                byte0 = 7;
            break;

        case 86014901: 
            if(s.equals("System.Char"))
                byte0 = 8;
            break;

        case -1622769195: 
            if(s.equals("System.Int16"))
                byte0 = 9;
            break;
        }
        switch(byte0)
        {
        case 0: // '\0'
            return new AnnotationStringElem(arg.getValueString(0), arg.getName());

        case 1: // '\001'
            return new AnnotationIntElem(arg.getValueInt32(0), arg.getName());

        case 2: // '\002'
            return new AnnotationFloatElem(arg.getValueFloat(0), arg.getName());

        case 3: // '\003'
            return new AnnotationDoubleElem(arg.getValueDouble(0), arg.getName());

        case 4: // '\004'
            return new AnnotationBooleanElem(arg.getValueInt32(0) == 1, arg.getName());

        case 5: // '\005'
            return new AnnotationLongElem(arg.getValueInt64(0), arg.getName());

        case 6: // '\006'
            return new AnnotationClassElem(arg.getType().getFullname(), arg.getName());

        case 7: // '\007'
            return new AnnotationIntElem(Byte.valueOf(Integer.valueOf(arg.getValueInt32(0)).byteValue()), arg.getName());

        case 8: // '\b'
            return new AnnotationIntElem(Character.valueOf((char)arg.getValueInt32(0)), arg.getName());

        case 9: // '\t'
            return new AnnotationIntElem(Short.valueOf((short)arg.getValueInt32(0)), arg.getName());
        }
        return new AnnotationClassElem(arg.getType().getFullname(), arg.getName());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dotnet/types/DotnetType);

}
