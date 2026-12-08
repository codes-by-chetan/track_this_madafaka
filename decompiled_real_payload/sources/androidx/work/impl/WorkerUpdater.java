package androidx.work.impl;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/*  JADX ERROR: NullPointerException in pass: ClassModifier
    java.lang.NullPointerException: Cannot invoke "java.util.List.forEach(java.util.function.Consumer)" because "blocks" is null
    	at jadx.core.utils.BlockUtils.collectAllInsns(BlockUtils.java:1030)
    	at jadx.core.dex.visitors.ClassModifier.removeBridgeMethod(ClassModifier.java:240)
    	at jadx.core.dex.visitors.ClassModifier.removeSyntheticMethods(ClassModifier.java:155)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.ClassModifier.visit(ClassModifier.java:65)
    */
/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* compiled from: WorkerUpdater.kt */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aD\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002\u001a\u001c\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007\u001a\u0014\u0010\u0016\u001a\u00020\u0017*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000fH\u0002\u001a\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0000¨\u0006\u001b"}, d2 = {"updateWorkImpl", "Landroidx/work/WorkManager$UpdateResult;", "processor", "Landroidx/work/impl/Processor;", "workDatabase", "Landroidx/work/impl/WorkDatabase;", "configuration", "Landroidx/work/Configuration;", "schedulers", "", "Landroidx/work/impl/Scheduler;", "newWorkSpec", "Landroidx/work/impl/model/WorkSpec;", "tags", "", "", "enqueueUniquelyNamedPeriodic", "Landroidx/work/Operation;", "Landroidx/work/impl/WorkManagerImpl;", "name", "workRequest", "Landroidx/work/WorkRequest;", "failWorkTypeChanged", "", "Landroidx/work/impl/OperationImpl;", "message", "Lcom/google/common/util/concurrent/ListenableFuture;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class WorkerUpdater {
    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1733470942 < 0) in method: androidx.work.impl.WorkerUpdater.$r8$lambda$6hF4UV_KFcgIJ23t-92ljW8iogk(androidx.work.impl.WorkManagerImpl, java.lang.String, androidx.work.impl.OperationImpl, kotlin.jvm.functions.Function0, androidx.work.WorkRequest):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1733470942 < 0)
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
    /* renamed from: $r8$lambda$6hF4UV_KFcgIJ23t-92ljW8iogk */
    public static /* synthetic */ void m185$r8$lambda$6hF4UV_KFcgIJ23t92ljW8iogk(androidx.work.impl.WorkManagerImpl r0, java.lang.String r1, androidx.work.impl.OperationImpl r2, kotlin.jvm.functions.Function0 r3, androidx.work.WorkRequest r4) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1733470942 < 0) in method: androidx.work.impl.WorkerUpdater.$r8$lambda$6hF4UV_KFcgIJ23t-92ljW8iogk(androidx.work.impl.WorkManagerImpl, java.lang.String, androidx.work.impl.OperationImpl, kotlin.jvm.functions.Function0, androidx.work.WorkRequest):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.WorkerUpdater.m185$r8$lambda$6hF4UV_KFcgIJ23t92ljW8iogk(androidx.work.impl.WorkManagerImpl, java.lang.String, androidx.work.impl.OperationImpl, kotlin.jvm.functions.Function0, androidx.work.WorkRequest):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1471381734 < 0) in method: androidx.work.impl.WorkerUpdater.$r8$lambda$GepulNPMhOlFPyPm3KlBPY3Z7XM(androidx.work.impl.utils.futures.SettableFuture, androidx.work.impl.WorkManagerImpl, androidx.work.WorkRequest):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1471381734 < 0)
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
    public static /* synthetic */ void $r8$lambda$GepulNPMhOlFPyPm3KlBPY3Z7XM(androidx.work.impl.utils.futures.SettableFuture r0, androidx.work.impl.WorkManagerImpl r1, androidx.work.WorkRequest r2) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1471381734 < 0) in method: androidx.work.impl.WorkerUpdater.$r8$lambda$GepulNPMhOlFPyPm3KlBPY3Z7XM(androidx.work.impl.utils.futures.SettableFuture, androidx.work.impl.WorkManagerImpl, androidx.work.WorkRequest):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.WorkerUpdater.$r8$lambda$GepulNPMhOlFPyPm3KlBPY3Z7XM(androidx.work.impl.utils.futures.SettableFuture, androidx.work.impl.WorkManagerImpl, androidx.work.WorkRequest):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-878457598 < 0) in method: androidx.work.impl.WorkerUpdater.$r8$lambda$tVg6EDB7tRl2_Gkh3Gh2mZTMa58(androidx.work.impl.WorkDatabase, androidx.work.impl.model.WorkSpec, androidx.work.impl.model.WorkSpec, java.util.List, java.lang.String, java.util.Set, boolean):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-878457598 < 0)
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
    public static /* synthetic */ void $r8$lambda$tVg6EDB7tRl2_Gkh3Gh2mZTMa58(androidx.work.impl.WorkDatabase r0, androidx.work.impl.model.WorkSpec r1, androidx.work.impl.model.WorkSpec r2, java.util.List r3, java.lang.String r4, java.util.Set r5, boolean r6) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-878457598 < 0) in method: androidx.work.impl.WorkerUpdater.$r8$lambda$tVg6EDB7tRl2_Gkh3Gh2mZTMa58(androidx.work.impl.WorkDatabase, androidx.work.impl.model.WorkSpec, androidx.work.impl.model.WorkSpec, java.util.List, java.lang.String, java.util.Set, boolean):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.WorkerUpdater.$r8$lambda$tVg6EDB7tRl2_Gkh3Gh2mZTMa58(androidx.work.impl.WorkDatabase, androidx.work.impl.model.WorkSpec, androidx.work.impl.model.WorkSpec, java.util.List, java.lang.String, java.util.Set, boolean):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-417010104 < 0) in method: androidx.work.impl.WorkerUpdater.enqueueUniquelyNamedPeriodic(androidx.work.impl.WorkManagerImpl, java.lang.String, androidx.work.WorkRequest):androidx.work.Operation, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-417010104 < 0)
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
    public static final androidx.work.Operation enqueueUniquelyNamedPeriodic(androidx.work.impl.WorkManagerImpl r0, java.lang.String r1, androidx.work.WorkRequest r2) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-417010104 < 0) in method: androidx.work.impl.WorkerUpdater.enqueueUniquelyNamedPeriodic(androidx.work.impl.WorkManagerImpl, java.lang.String, androidx.work.WorkRequest):androidx.work.Operation, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.WorkerUpdater.enqueueUniquelyNamedPeriodic(androidx.work.impl.WorkManagerImpl, java.lang.String, androidx.work.WorkRequest):androidx.work.Operation");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-99023458 < 0) in method: androidx.work.impl.WorkerUpdater.enqueueUniquelyNamedPeriodic$lambda$4(androidx.work.impl.WorkManagerImpl, java.lang.String, androidx.work.impl.OperationImpl, kotlin.jvm.functions.Function0, androidx.work.WorkRequest):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-99023458 < 0)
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
    private static final void enqueueUniquelyNamedPeriodic$lambda$4(androidx.work.impl.WorkManagerImpl r0, java.lang.String r1, androidx.work.impl.OperationImpl r2, kotlin.jvm.functions.Function0 r3, androidx.work.WorkRequest r4) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-99023458 < 0) in method: androidx.work.impl.WorkerUpdater.enqueueUniquelyNamedPeriodic$lambda$4(androidx.work.impl.WorkManagerImpl, java.lang.String, androidx.work.impl.OperationImpl, kotlin.jvm.functions.Function0, androidx.work.WorkRequest):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.WorkerUpdater.enqueueUniquelyNamedPeriodic$lambda$4(androidx.work.impl.WorkManagerImpl, java.lang.String, androidx.work.impl.OperationImpl, kotlin.jvm.functions.Function0, androidx.work.WorkRequest):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1651801749 > 10664496) in method: androidx.work.impl.WorkerUpdater.failWorkTypeChanged(androidx.work.impl.OperationImpl, java.lang.String):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1651801749 > 10664496)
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
    private static final void failWorkTypeChanged(androidx.work.impl.OperationImpl r0, java.lang.String r1) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1651801749 > 10664496) in method: androidx.work.impl.WorkerUpdater.failWorkTypeChanged(androidx.work.impl.OperationImpl, java.lang.String):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.WorkerUpdater.failWorkTypeChanged(androidx.work.impl.OperationImpl, java.lang.String):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-139098580 < 0) in method: androidx.work.impl.WorkerUpdater.updateWorkImpl(androidx.work.impl.Processor, androidx.work.impl.WorkDatabase, androidx.work.Configuration, java.util.List<? extends androidx.work.impl.Scheduler>, androidx.work.impl.model.WorkSpec, java.util.Set<java.lang.String>):androidx.work.WorkManager$UpdateResult, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-139098580 < 0)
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
    private static final androidx.work.WorkManager.UpdateResult updateWorkImpl(androidx.work.impl.Processor r0, androidx.work.impl.WorkDatabase r1, androidx.work.Configuration r2, java.util.List<? extends androidx.work.impl.Scheduler> r3, androidx.work.impl.model.WorkSpec r4, java.util.Set<java.lang.String> r5) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-139098580 < 0) in method: androidx.work.impl.WorkerUpdater.updateWorkImpl(androidx.work.impl.Processor, androidx.work.impl.WorkDatabase, androidx.work.Configuration, java.util.List<? extends androidx.work.impl.Scheduler>, androidx.work.impl.model.WorkSpec, java.util.Set<java.lang.String>):androidx.work.WorkManager$UpdateResult, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.WorkerUpdater.updateWorkImpl(androidx.work.impl.Processor, androidx.work.impl.WorkDatabase, androidx.work.Configuration, java.util.List, androidx.work.impl.model.WorkSpec, java.util.Set):androidx.work.WorkManager$UpdateResult");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-279947785 < 0) in method: androidx.work.impl.WorkerUpdater.updateWorkImpl(androidx.work.impl.WorkManagerImpl, androidx.work.WorkRequest):com.google.common.util.concurrent.ListenableFuture<androidx.work.WorkManager$UpdateResult>, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-279947785 < 0)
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
    public static final com.google.common.util.concurrent.ListenableFuture<androidx.work.WorkManager.UpdateResult> updateWorkImpl(androidx.work.impl.WorkManagerImpl r0, androidx.work.WorkRequest r1) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-279947785 < 0) in method: androidx.work.impl.WorkerUpdater.updateWorkImpl(androidx.work.impl.WorkManagerImpl, androidx.work.WorkRequest):com.google.common.util.concurrent.ListenableFuture<androidx.work.WorkManager$UpdateResult>, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.WorkerUpdater.updateWorkImpl(androidx.work.impl.WorkManagerImpl, androidx.work.WorkRequest):com.google.common.util.concurrent.ListenableFuture");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-763155856 < 0) in method: androidx.work.impl.WorkerUpdater.updateWorkImpl$lambda$2(androidx.work.impl.WorkDatabase, androidx.work.impl.model.WorkSpec, androidx.work.impl.model.WorkSpec, java.util.List, java.lang.String, java.util.Set, boolean):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-763155856 < 0)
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
    private static final void updateWorkImpl$lambda$2(androidx.work.impl.WorkDatabase r0, androidx.work.impl.model.WorkSpec r1, androidx.work.impl.model.WorkSpec r2, java.util.List r3, java.lang.String r4, java.util.Set r5, boolean r6) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-763155856 < 0) in method: androidx.work.impl.WorkerUpdater.updateWorkImpl$lambda$2(androidx.work.impl.WorkDatabase, androidx.work.impl.model.WorkSpec, androidx.work.impl.model.WorkSpec, java.util.List, java.lang.String, java.util.Set, boolean):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.WorkerUpdater.updateWorkImpl$lambda$2(androidx.work.impl.WorkDatabase, androidx.work.impl.model.WorkSpec, androidx.work.impl.model.WorkSpec, java.util.List, java.lang.String, java.util.Set, boolean):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-729585543 < 0) in method: androidx.work.impl.WorkerUpdater.updateWorkImpl$lambda$3(androidx.work.impl.utils.futures.SettableFuture, androidx.work.impl.WorkManagerImpl, androidx.work.WorkRequest):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-729585543 < 0)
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
    private static final void updateWorkImpl$lambda$3(androidx.work.impl.utils.futures.SettableFuture r0, androidx.work.impl.WorkManagerImpl r1, androidx.work.WorkRequest r2) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-729585543 < 0) in method: androidx.work.impl.WorkerUpdater.updateWorkImpl$lambda$3(androidx.work.impl.utils.futures.SettableFuture, androidx.work.impl.WorkManagerImpl, androidx.work.WorkRequest):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.WorkerUpdater.updateWorkImpl$lambda$3(androidx.work.impl.utils.futures.SettableFuture, androidx.work.impl.WorkManagerImpl, androidx.work.WorkRequest):void");
    }
}
