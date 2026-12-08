package com.google.firebase.components;

import java.util.List;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes3.dex */
public interface ComponentRegistrarProcessor {
    public static final ComponentRegistrarProcessor NOOP = null;

    List<Component<?>> processRegistrar(ComponentRegistrar componentRegistrar);
}
