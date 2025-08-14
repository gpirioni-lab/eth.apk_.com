package com.facebook.hermes.intl;

import com.facebook.hermes.intl.LocaleMatcher;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public abstract class LocaleResolver {
    public static HashMap resolveLocale(List list, Object obj, List list2) {
        LocaleMatcher.LocaleMatchResult localeMatchResult;
        HashMap hashMap = new HashMap();
        if (JSObjects.getJavaString(JSObjects.Get(obj, "localeMatcher")).equals("lookup")) {
            localeMatchResult = LocaleMatcher.lookupMatch((String[]) list.toArray(new String[list.size()]));
        } else {
            localeMatchResult = LocaleMatcher.bestFitMatch((String[]) list.toArray(new String[list.size()]));
        }
        HashSet<String> hashSet = new HashSet<>();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object Null = JSObjects.Null();
            if (!localeMatchResult.extensions.isEmpty() && localeMatchResult.extensions.containsKey(str)) {
                String str2 = (String) localeMatchResult.extensions.get(str);
                boolean isEmpty = str2.isEmpty();
                String str3 = str2;
                if (isEmpty) {
                    str3 = JSObjects.newString("true");
                }
                hashSet.add(str);
                Null = str3;
            }
            if (JSObjects.getJavaMap(obj).containsKey(str)) {
                Object Get = JSObjects.Get(obj, str);
                if (JSObjects.isString(Get) && JSObjects.getJavaString(Get).isEmpty()) {
                    Get = JSObjects.newBoolean(true);
                }
                if (!JSObjects.isUndefined(Get) && !Get.equals(Null)) {
                    hashSet.remove(str);
                    Null = Get;
                }
            }
            if (!JSObjects.isNull(Null)) {
                Null = UnicodeExtensionKeys.resolveKnownAliases(str, Null);
            }
            if (!JSObjects.isString(Null) || UnicodeExtensionKeys.isValidKeyword(str, JSObjects.getJavaString(Null), localeMatchResult.matchedLocale)) {
                hashMap.put(str, Null);
            } else {
                hashMap.put(str, JSObjects.Null());
            }
        }
        for (String str4 : hashSet) {
            ArrayList arrayList = new ArrayList();
            String javaString = JSObjects.getJavaString(UnicodeExtensionKeys.resolveKnownAliases(str4, JSObjects.newString((String) localeMatchResult.extensions.get(str4))));
            if (!JSObjects.isString(javaString) || UnicodeExtensionKeys.isValidKeyword(str4, JSObjects.getJavaString(javaString), localeMatchResult.matchedLocale)) {
                arrayList.add(javaString);
                localeMatchResult.matchedLocale.setUnicodeExtensions(str4, arrayList);
            }
        }
        hashMap.put("locale", localeMatchResult.matchedLocale);
        return hashMap;
    }
}
