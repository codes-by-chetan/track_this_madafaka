package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Result;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* loaded from: classes.dex */
public class PendingResultUtil {
    private static final zas zaa = null;

    /* compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public interface ResultConverter<R extends Result, T> {
        T convert(R r);
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1506621313 < 0) in method: com.google.android.gms.common.internal.PendingResultUtil.toResponseTask(com.google.android.gms.common.api.PendingResult<R extends com.google.android.gms.common.api.Result>, T extends com.google.android.gms.common.api.Response<R>):com.google.android.gms.tasks.Task<T extends com.google.android.gms.common.api.Response<R>>, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1506621313 < 0)
        	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
        	at java.base/java.nio.Buffer.position(Unknown Source)
        	at java.base/java.nio.ByteBuffer.position(Unknown Source)
        	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
        	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
        	... 6 more
        */
    public static <R extends com.google.android.gms.common.api.Result, T extends com.google.android.gms.common.api.Response<R>> com.google.android.gms.tasks.Task<T> toResponseTask(com.google.android.gms.common.api.PendingResult<R> r0, T r1) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1506621313 < 0) in method: com.google.android.gms.common.internal.PendingResultUtil.toResponseTask(com.google.android.gms.common.api.PendingResult<R extends com.google.android.gms.common.api.Result>, T extends com.google.android.gms.common.api.Response<R>):com.google.android.gms.tasks.Task<T extends com.google.android.gms.common.api.Response<R>>, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.PendingResultUtil.toResponseTask(com.google.android.gms.common.api.PendingResult, com.google.android.gms.common.api.Response):com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1286205358 > 10664496) in method: com.google.android.gms.common.internal.PendingResultUtil.toTask(com.google.android.gms.common.api.PendingResult<R extends com.google.android.gms.common.api.Result>, com.google.android.gms.common.internal.PendingResultUtil$ResultConverter<R extends com.google.android.gms.common.api.Result, T>):com.google.android.gms.tasks.Task<T>, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1286205358 > 10664496)
        	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
        	at java.base/java.nio.Buffer.position(Unknown Source)
        	at java.base/java.nio.ByteBuffer.position(Unknown Source)
        	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
        	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
        	... 6 more
        */
    public static <R extends com.google.android.gms.common.api.Result, T> com.google.android.gms.tasks.Task<T> toTask(com.google.android.gms.common.api.PendingResult<R> r0, com.google.android.gms.common.internal.PendingResultUtil.ResultConverter<R, T> r1) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1286205358 > 10664496) in method: com.google.android.gms.common.internal.PendingResultUtil.toTask(com.google.android.gms.common.api.PendingResult<R extends com.google.android.gms.common.api.Result>, com.google.android.gms.common.internal.PendingResultUtil$ResultConverter<R extends com.google.android.gms.common.api.Result, T>):com.google.android.gms.tasks.Task<T>, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.PendingResultUtil.toTask(com.google.android.gms.common.api.PendingResult, com.google.android.gms.common.internal.PendingResultUtil$ResultConverter):com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-241160306 < 0) in method: com.google.android.gms.common.internal.PendingResultUtil.toVoidTask(com.google.android.gms.common.api.PendingResult<R extends com.google.android.gms.common.api.Result>):com.google.android.gms.tasks.Task<java.lang.Void>, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-241160306 < 0)
        	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
        	at java.base/java.nio.Buffer.position(Unknown Source)
        	at java.base/java.nio.ByteBuffer.position(Unknown Source)
        	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
        	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
        	... 6 more
        */
    public static <R extends com.google.android.gms.common.api.Result> com.google.android.gms.tasks.Task<java.lang.Void> toVoidTask(com.google.android.gms.common.api.PendingResult<R> r0) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-241160306 < 0) in method: com.google.android.gms.common.internal.PendingResultUtil.toVoidTask(com.google.android.gms.common.api.PendingResult<R extends com.google.android.gms.common.api.Result>):com.google.android.gms.tasks.Task<java.lang.Void>, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.PendingResultUtil.toVoidTask(com.google.android.gms.common.api.PendingResult):com.google.android.gms.tasks.Task");
    }
}
