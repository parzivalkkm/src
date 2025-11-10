// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassLoaderUtils.java

package soot.util.annotations;

import java.lang.reflect.Array;

public class ClassLoaderUtils
{

    public ClassLoaderUtils()
    {
    }

    public static Class loadClass(String className)
        throws ClassNotFoundException
    {
        return loadClass(className, true);
    }

    public static Class loadClass(String className, boolean allowPrimitives)
        throws ClassNotFoundException
    {
        if(allowPrimitives)
        {
            String s = className;
            byte byte0 = -1;
            switch(s.hashCode())
            {
            case 66: // 'B'
                if(s.equals("B"))
                    byte0 = 0;
                break;

            case 3039496: 
                if(s.equals("byte"))
                    byte0 = 1;
                break;

            case 67: // 'C'
                if(s.equals("C"))
                    byte0 = 2;
                break;

            case 3052374: 
                if(s.equals("char"))
                    byte0 = 3;
                break;

            case 68: // 'D'
                if(s.equals("D"))
                    byte0 = 4;
                break;

            case -1325958191: 
                if(s.equals("double"))
                    byte0 = 5;
                break;

            case 70: // 'F'
                if(s.equals("F"))
                    byte0 = 6;
                break;

            case 97526364: 
                if(s.equals("float"))
                    byte0 = 7;
                break;

            case 73: // 'I'
                if(s.equals("I"))
                    byte0 = 8;
                break;

            case 104431: 
                if(s.equals("int"))
                    byte0 = 9;
                break;

            case 74: // 'J'
                if(s.equals("J"))
                    byte0 = 10;
                break;

            case 3327612: 
                if(s.equals("long"))
                    byte0 = 11;
                break;

            case 83: // 'S'
                if(s.equals("S"))
                    byte0 = 12;
                break;

            case 109413500: 
                if(s.equals("short"))
                    byte0 = 13;
                break;

            case 90: // 'Z'
                if(s.equals("Z"))
                    byte0 = 14;
                break;

            case 64711720: 
                if(s.equals("boolean"))
                    byte0 = 15;
                break;

            case 86: // 'V'
                if(s.equals("V"))
                    byte0 = 16;
                break;

            case 3625364: 
                if(s.equals("void"))
                    byte0 = 17;
                break;
            }
            switch(byte0)
            {
            case 0: // '\0'
            case 1: // '\001'
                return Byte.TYPE;

            case 2: // '\002'
            case 3: // '\003'
                return Character.TYPE;

            case 4: // '\004'
            case 5: // '\005'
                return Double.TYPE;

            case 6: // '\006'
            case 7: // '\007'
                return Float.TYPE;

            case 8: // '\b'
            case 9: // '\t'
                return Integer.TYPE;

            case 10: // '\n'
            case 11: // '\013'
                return Long.TYPE;

            case 12: // '\f'
            case 13: // '\r'
                return Short.TYPE;

            case 14: // '\016'
            case 15: // '\017'
                return Boolean.TYPE;

            case 16: // '\020'
            case 17: // '\021'
                return Void.TYPE;
            }
        }
        if(className.startsWith("L") && className.endsWith(";"))
            return loadClass(className.substring(1, className.length() - 1), false);
        int arrayDimension;
        for(arrayDimension = 0; className.charAt(arrayDimension) == '['; arrayDimension++);
        if(arrayDimension == 0)
        {
            return Class.forName(className);
        } else
        {
            Class baseClass = loadClass(className.substring(arrayDimension));
            return Array.newInstance(baseClass, new int[arrayDimension]).getClass();
        }
    }
}
