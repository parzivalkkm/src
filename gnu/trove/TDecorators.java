// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDecorators.java

package gnu.trove;

import gnu.trove.decorator.TByteByteMapDecorator;
import gnu.trove.decorator.TByteCharMapDecorator;
import gnu.trove.decorator.TByteDoubleMapDecorator;
import gnu.trove.decorator.TByteFloatMapDecorator;
import gnu.trove.decorator.TByteIntMapDecorator;
import gnu.trove.decorator.TByteListDecorator;
import gnu.trove.decorator.TByteLongMapDecorator;
import gnu.trove.decorator.TByteObjectMapDecorator;
import gnu.trove.decorator.TByteSetDecorator;
import gnu.trove.decorator.TByteShortMapDecorator;
import gnu.trove.decorator.TCharByteMapDecorator;
import gnu.trove.decorator.TCharCharMapDecorator;
import gnu.trove.decorator.TCharDoubleMapDecorator;
import gnu.trove.decorator.TCharFloatMapDecorator;
import gnu.trove.decorator.TCharIntMapDecorator;
import gnu.trove.decorator.TCharListDecorator;
import gnu.trove.decorator.TCharLongMapDecorator;
import gnu.trove.decorator.TCharObjectMapDecorator;
import gnu.trove.decorator.TCharSetDecorator;
import gnu.trove.decorator.TCharShortMapDecorator;
import gnu.trove.decorator.TDoubleByteMapDecorator;
import gnu.trove.decorator.TDoubleCharMapDecorator;
import gnu.trove.decorator.TDoubleDoubleMapDecorator;
import gnu.trove.decorator.TDoubleFloatMapDecorator;
import gnu.trove.decorator.TDoubleIntMapDecorator;
import gnu.trove.decorator.TDoubleListDecorator;
import gnu.trove.decorator.TDoubleLongMapDecorator;
import gnu.trove.decorator.TDoubleObjectMapDecorator;
import gnu.trove.decorator.TDoubleSetDecorator;
import gnu.trove.decorator.TDoubleShortMapDecorator;
import gnu.trove.decorator.TFloatByteMapDecorator;
import gnu.trove.decorator.TFloatCharMapDecorator;
import gnu.trove.decorator.TFloatDoubleMapDecorator;
import gnu.trove.decorator.TFloatFloatMapDecorator;
import gnu.trove.decorator.TFloatIntMapDecorator;
import gnu.trove.decorator.TFloatListDecorator;
import gnu.trove.decorator.TFloatLongMapDecorator;
import gnu.trove.decorator.TFloatObjectMapDecorator;
import gnu.trove.decorator.TFloatSetDecorator;
import gnu.trove.decorator.TFloatShortMapDecorator;
import gnu.trove.decorator.TIntByteMapDecorator;
import gnu.trove.decorator.TIntCharMapDecorator;
import gnu.trove.decorator.TIntDoubleMapDecorator;
import gnu.trove.decorator.TIntFloatMapDecorator;
import gnu.trove.decorator.TIntIntMapDecorator;
import gnu.trove.decorator.TIntListDecorator;
import gnu.trove.decorator.TIntLongMapDecorator;
import gnu.trove.decorator.TIntObjectMapDecorator;
import gnu.trove.decorator.TIntSetDecorator;
import gnu.trove.decorator.TIntShortMapDecorator;
import gnu.trove.decorator.TLongByteMapDecorator;
import gnu.trove.decorator.TLongCharMapDecorator;
import gnu.trove.decorator.TLongDoubleMapDecorator;
import gnu.trove.decorator.TLongFloatMapDecorator;
import gnu.trove.decorator.TLongIntMapDecorator;
import gnu.trove.decorator.TLongListDecorator;
import gnu.trove.decorator.TLongLongMapDecorator;
import gnu.trove.decorator.TLongObjectMapDecorator;
import gnu.trove.decorator.TLongSetDecorator;
import gnu.trove.decorator.TLongShortMapDecorator;
import gnu.trove.decorator.TObjectByteMapDecorator;
import gnu.trove.decorator.TObjectCharMapDecorator;
import gnu.trove.decorator.TObjectDoubleMapDecorator;
import gnu.trove.decorator.TObjectFloatMapDecorator;
import gnu.trove.decorator.TObjectIntMapDecorator;
import gnu.trove.decorator.TObjectLongMapDecorator;
import gnu.trove.decorator.TObjectShortMapDecorator;
import gnu.trove.decorator.TShortByteMapDecorator;
import gnu.trove.decorator.TShortCharMapDecorator;
import gnu.trove.decorator.TShortDoubleMapDecorator;
import gnu.trove.decorator.TShortFloatMapDecorator;
import gnu.trove.decorator.TShortIntMapDecorator;
import gnu.trove.decorator.TShortListDecorator;
import gnu.trove.decorator.TShortLongMapDecorator;
import gnu.trove.decorator.TShortObjectMapDecorator;
import gnu.trove.decorator.TShortSetDecorator;
import gnu.trove.decorator.TShortShortMapDecorator;
import gnu.trove.list.TByteList;
import gnu.trove.list.TCharList;
import gnu.trove.list.TDoubleList;
import gnu.trove.list.TFloatList;
import gnu.trove.list.TIntList;
import gnu.trove.list.TLongList;
import gnu.trove.list.TShortList;
import gnu.trove.map.TByteByteMap;
import gnu.trove.map.TByteCharMap;
import gnu.trove.map.TByteDoubleMap;
import gnu.trove.map.TByteFloatMap;
import gnu.trove.map.TByteIntMap;
import gnu.trove.map.TByteLongMap;
import gnu.trove.map.TByteObjectMap;
import gnu.trove.map.TByteShortMap;
import gnu.trove.map.TCharByteMap;
import gnu.trove.map.TCharCharMap;
import gnu.trove.map.TCharDoubleMap;
import gnu.trove.map.TCharFloatMap;
import gnu.trove.map.TCharIntMap;
import gnu.trove.map.TCharLongMap;
import gnu.trove.map.TCharObjectMap;
import gnu.trove.map.TCharShortMap;
import gnu.trove.map.TDoubleByteMap;
import gnu.trove.map.TDoubleCharMap;
import gnu.trove.map.TDoubleDoubleMap;
import gnu.trove.map.TDoubleFloatMap;
import gnu.trove.map.TDoubleIntMap;
import gnu.trove.map.TDoubleLongMap;
import gnu.trove.map.TDoubleObjectMap;
import gnu.trove.map.TDoubleShortMap;
import gnu.trove.map.TFloatByteMap;
import gnu.trove.map.TFloatCharMap;
import gnu.trove.map.TFloatDoubleMap;
import gnu.trove.map.TFloatFloatMap;
import gnu.trove.map.TFloatIntMap;
import gnu.trove.map.TFloatLongMap;
import gnu.trove.map.TFloatObjectMap;
import gnu.trove.map.TFloatShortMap;
import gnu.trove.map.TIntByteMap;
import gnu.trove.map.TIntCharMap;
import gnu.trove.map.TIntDoubleMap;
import gnu.trove.map.TIntFloatMap;
import gnu.trove.map.TIntIntMap;
import gnu.trove.map.TIntLongMap;
import gnu.trove.map.TIntObjectMap;
import gnu.trove.map.TIntShortMap;
import gnu.trove.map.TLongByteMap;
import gnu.trove.map.TLongCharMap;
import gnu.trove.map.TLongDoubleMap;
import gnu.trove.map.TLongFloatMap;
import gnu.trove.map.TLongIntMap;
import gnu.trove.map.TLongLongMap;
import gnu.trove.map.TLongObjectMap;
import gnu.trove.map.TLongShortMap;
import gnu.trove.map.TObjectByteMap;
import gnu.trove.map.TObjectCharMap;
import gnu.trove.map.TObjectDoubleMap;
import gnu.trove.map.TObjectFloatMap;
import gnu.trove.map.TObjectIntMap;
import gnu.trove.map.TObjectLongMap;
import gnu.trove.map.TObjectShortMap;
import gnu.trove.map.TShortByteMap;
import gnu.trove.map.TShortCharMap;
import gnu.trove.map.TShortDoubleMap;
import gnu.trove.map.TShortFloatMap;
import gnu.trove.map.TShortIntMap;
import gnu.trove.map.TShortLongMap;
import gnu.trove.map.TShortObjectMap;
import gnu.trove.map.TShortShortMap;
import gnu.trove.set.TByteSet;
import gnu.trove.set.TCharSet;
import gnu.trove.set.TDoubleSet;
import gnu.trove.set.TFloatSet;
import gnu.trove.set.TIntSet;
import gnu.trove.set.TLongSet;
import gnu.trove.set.TShortSet;
import java.util.*;

public class TDecorators
{

    private TDecorators()
    {
    }

    public static Map wrap(TDoubleDoubleMap map)
    {
        return new TDoubleDoubleMapDecorator(map);
    }

    public static Map wrap(TDoubleFloatMap map)
    {
        return new TDoubleFloatMapDecorator(map);
    }

    public static Map wrap(TDoubleIntMap map)
    {
        return new TDoubleIntMapDecorator(map);
    }

    public static Map wrap(TDoubleLongMap map)
    {
        return new TDoubleLongMapDecorator(map);
    }

    public static Map wrap(TDoubleByteMap map)
    {
        return new TDoubleByteMapDecorator(map);
    }

    public static Map wrap(TDoubleShortMap map)
    {
        return new TDoubleShortMapDecorator(map);
    }

    public static Map wrap(TDoubleCharMap map)
    {
        return new TDoubleCharMapDecorator(map);
    }

    public static Map wrap(TFloatDoubleMap map)
    {
        return new TFloatDoubleMapDecorator(map);
    }

    public static Map wrap(TFloatFloatMap map)
    {
        return new TFloatFloatMapDecorator(map);
    }

    public static Map wrap(TFloatIntMap map)
    {
        return new TFloatIntMapDecorator(map);
    }

    public static Map wrap(TFloatLongMap map)
    {
        return new TFloatLongMapDecorator(map);
    }

    public static Map wrap(TFloatByteMap map)
    {
        return new TFloatByteMapDecorator(map);
    }

    public static Map wrap(TFloatShortMap map)
    {
        return new TFloatShortMapDecorator(map);
    }

    public static Map wrap(TFloatCharMap map)
    {
        return new TFloatCharMapDecorator(map);
    }

    public static Map wrap(TIntDoubleMap map)
    {
        return new TIntDoubleMapDecorator(map);
    }

    public static Map wrap(TIntFloatMap map)
    {
        return new TIntFloatMapDecorator(map);
    }

    public static Map wrap(TIntIntMap map)
    {
        return new TIntIntMapDecorator(map);
    }

    public static Map wrap(TIntLongMap map)
    {
        return new TIntLongMapDecorator(map);
    }

    public static Map wrap(TIntByteMap map)
    {
        return new TIntByteMapDecorator(map);
    }

    public static Map wrap(TIntShortMap map)
    {
        return new TIntShortMapDecorator(map);
    }

    public static Map wrap(TIntCharMap map)
    {
        return new TIntCharMapDecorator(map);
    }

    public static Map wrap(TLongDoubleMap map)
    {
        return new TLongDoubleMapDecorator(map);
    }

    public static Map wrap(TLongFloatMap map)
    {
        return new TLongFloatMapDecorator(map);
    }

    public static Map wrap(TLongIntMap map)
    {
        return new TLongIntMapDecorator(map);
    }

    public static Map wrap(TLongLongMap map)
    {
        return new TLongLongMapDecorator(map);
    }

    public static Map wrap(TLongByteMap map)
    {
        return new TLongByteMapDecorator(map);
    }

    public static Map wrap(TLongShortMap map)
    {
        return new TLongShortMapDecorator(map);
    }

    public static Map wrap(TLongCharMap map)
    {
        return new TLongCharMapDecorator(map);
    }

    public static Map wrap(TByteDoubleMap map)
    {
        return new TByteDoubleMapDecorator(map);
    }

    public static Map wrap(TByteFloatMap map)
    {
        return new TByteFloatMapDecorator(map);
    }

    public static Map wrap(TByteIntMap map)
    {
        return new TByteIntMapDecorator(map);
    }

    public static Map wrap(TByteLongMap map)
    {
        return new TByteLongMapDecorator(map);
    }

    public static Map wrap(TByteByteMap map)
    {
        return new TByteByteMapDecorator(map);
    }

    public static Map wrap(TByteShortMap map)
    {
        return new TByteShortMapDecorator(map);
    }

    public static Map wrap(TByteCharMap map)
    {
        return new TByteCharMapDecorator(map);
    }

    public static Map wrap(TShortDoubleMap map)
    {
        return new TShortDoubleMapDecorator(map);
    }

    public static Map wrap(TShortFloatMap map)
    {
        return new TShortFloatMapDecorator(map);
    }

    public static Map wrap(TShortIntMap map)
    {
        return new TShortIntMapDecorator(map);
    }

    public static Map wrap(TShortLongMap map)
    {
        return new TShortLongMapDecorator(map);
    }

    public static Map wrap(TShortByteMap map)
    {
        return new TShortByteMapDecorator(map);
    }

    public static Map wrap(TShortShortMap map)
    {
        return new TShortShortMapDecorator(map);
    }

    public static Map wrap(TShortCharMap map)
    {
        return new TShortCharMapDecorator(map);
    }

    public static Map wrap(TCharDoubleMap map)
    {
        return new TCharDoubleMapDecorator(map);
    }

    public static Map wrap(TCharFloatMap map)
    {
        return new TCharFloatMapDecorator(map);
    }

    public static Map wrap(TCharIntMap map)
    {
        return new TCharIntMapDecorator(map);
    }

    public static Map wrap(TCharLongMap map)
    {
        return new TCharLongMapDecorator(map);
    }

    public static Map wrap(TCharByteMap map)
    {
        return new TCharByteMapDecorator(map);
    }

    public static Map wrap(TCharShortMap map)
    {
        return new TCharShortMapDecorator(map);
    }

    public static Map wrap(TCharCharMap map)
    {
        return new TCharCharMapDecorator(map);
    }

    public static Map wrap(TObjectDoubleMap map)
    {
        return new TObjectDoubleMapDecorator(map);
    }

    public static Map wrap(TObjectFloatMap map)
    {
        return new TObjectFloatMapDecorator(map);
    }

    public static Map wrap(TObjectIntMap map)
    {
        return new TObjectIntMapDecorator(map);
    }

    public static Map wrap(TObjectLongMap map)
    {
        return new TObjectLongMapDecorator(map);
    }

    public static Map wrap(TObjectByteMap map)
    {
        return new TObjectByteMapDecorator(map);
    }

    public static Map wrap(TObjectShortMap map)
    {
        return new TObjectShortMapDecorator(map);
    }

    public static Map wrap(TObjectCharMap map)
    {
        return new TObjectCharMapDecorator(map);
    }

    public static Map wrap(TDoubleObjectMap map)
    {
        return new TDoubleObjectMapDecorator(map);
    }

    public static Map wrap(TFloatObjectMap map)
    {
        return new TFloatObjectMapDecorator(map);
    }

    public static Map wrap(TIntObjectMap map)
    {
        return new TIntObjectMapDecorator(map);
    }

    public static Map wrap(TLongObjectMap map)
    {
        return new TLongObjectMapDecorator(map);
    }

    public static Map wrap(TByteObjectMap map)
    {
        return new TByteObjectMapDecorator(map);
    }

    public static Map wrap(TShortObjectMap map)
    {
        return new TShortObjectMapDecorator(map);
    }

    public static Map wrap(TCharObjectMap map)
    {
        return new TCharObjectMapDecorator(map);
    }

    public static Set wrap(TDoubleSet set)
    {
        return new TDoubleSetDecorator(set);
    }

    public static Set wrap(TFloatSet set)
    {
        return new TFloatSetDecorator(set);
    }

    public static Set wrap(TIntSet set)
    {
        return new TIntSetDecorator(set);
    }

    public static Set wrap(TLongSet set)
    {
        return new TLongSetDecorator(set);
    }

    public static Set wrap(TByteSet set)
    {
        return new TByteSetDecorator(set);
    }

    public static Set wrap(TShortSet set)
    {
        return new TShortSetDecorator(set);
    }

    public static Set wrap(TCharSet set)
    {
        return new TCharSetDecorator(set);
    }

    public static List wrap(TDoubleList list)
    {
        return new TDoubleListDecorator(list);
    }

    public static List wrap(TFloatList list)
    {
        return new TFloatListDecorator(list);
    }

    public static List wrap(TIntList list)
    {
        return new TIntListDecorator(list);
    }

    public static List wrap(TLongList list)
    {
        return new TLongListDecorator(list);
    }

    public static List wrap(TByteList list)
    {
        return new TByteListDecorator(list);
    }

    public static List wrap(TShortList list)
    {
        return new TShortListDecorator(list);
    }

    public static List wrap(TCharList list)
    {
        return new TCharListDecorator(list);
    }
}
