package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.concurrent.Executor;
import javax.inject.Provider;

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
/* loaded from: classes.dex */
public final class Uploader_Factory implements Factory<Uploader> {
    private final Provider<BackendRegistry> backendRegistryProvider;
    private final Provider<ClientHealthMetricsStore> clientHealthMetricsStoreProvider;
    private final Provider<Clock> clockProvider;
    private final Provider<Context> contextProvider;
    private final Provider<EventStore> eventStoreProvider;
    private final Provider<Executor> executorProvider;
    private final Provider<SynchronizationGuard> guardProvider;
    private final Provider<Clock> uptimeClockProvider;
    private final Provider<WorkScheduler> workSchedulerProvider;

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-527396442 < 0) in method: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.<init>(javax.inject.Provider<android.content.Context>, javax.inject.Provider<com.google.android.datatransport.runtime.backends.BackendRegistry>, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.persistence.EventStore>, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler>, javax.inject.Provider<java.util.concurrent.Executor>, javax.inject.Provider<com.google.android.datatransport.runtime.synchronization.SynchronizationGuard>, javax.inject.Provider<com.google.android.datatransport.runtime.time.Clock>, javax.inject.Provider<com.google.android.datatransport.runtime.time.Clock>, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore>):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-527396442 < 0)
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
    public Uploader_Factory(javax.inject.Provider<android.content.Context> r1, javax.inject.Provider<com.google.android.datatransport.runtime.backends.BackendRegistry> r2, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.persistence.EventStore> r3, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler> r4, javax.inject.Provider<java.util.concurrent.Executor> r5, javax.inject.Provider<com.google.android.datatransport.runtime.synchronization.SynchronizationGuard> r6, javax.inject.Provider<com.google.android.datatransport.runtime.time.Clock> r7, javax.inject.Provider<com.google.android.datatransport.runtime.time.Clock> r8, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore> r9) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-527396442 < 0) in method: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.<init>(javax.inject.Provider<android.content.Context>, javax.inject.Provider<com.google.android.datatransport.runtime.backends.BackendRegistry>, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.persistence.EventStore>, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler>, javax.inject.Provider<java.util.concurrent.Executor>, javax.inject.Provider<com.google.android.datatransport.runtime.synchronization.SynchronizationGuard>, javax.inject.Provider<com.google.android.datatransport.runtime.time.Clock>, javax.inject.Provider<com.google.android.datatransport.runtime.time.Clock>, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore>):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.<init>(javax.inject.Provider, javax.inject.Provider, javax.inject.Provider, javax.inject.Provider, javax.inject.Provider, javax.inject.Provider, javax.inject.Provider, javax.inject.Provider, javax.inject.Provider):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (2002973422 > 10664496) in method: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.create(javax.inject.Provider<android.content.Context>, javax.inject.Provider<com.google.android.datatransport.runtime.backends.BackendRegistry>, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.persistence.EventStore>, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler>, javax.inject.Provider<java.util.concurrent.Executor>, javax.inject.Provider<com.google.android.datatransport.runtime.synchronization.SynchronizationGuard>, javax.inject.Provider<com.google.android.datatransport.runtime.time.Clock>, javax.inject.Provider<com.google.android.datatransport.runtime.time.Clock>, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore>):com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (2002973422 > 10664496)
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
    public static com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory create(javax.inject.Provider<android.content.Context> r0, javax.inject.Provider<com.google.android.datatransport.runtime.backends.BackendRegistry> r1, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.persistence.EventStore> r2, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler> r3, javax.inject.Provider<java.util.concurrent.Executor> r4, javax.inject.Provider<com.google.android.datatransport.runtime.synchronization.SynchronizationGuard> r5, javax.inject.Provider<com.google.android.datatransport.runtime.time.Clock> r6, javax.inject.Provider<com.google.android.datatransport.runtime.time.Clock> r7, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore> r8) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (2002973422 > 10664496) in method: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.create(javax.inject.Provider<android.content.Context>, javax.inject.Provider<com.google.android.datatransport.runtime.backends.BackendRegistry>, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.persistence.EventStore>, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler>, javax.inject.Provider<java.util.concurrent.Executor>, javax.inject.Provider<com.google.android.datatransport.runtime.synchronization.SynchronizationGuard>, javax.inject.Provider<com.google.android.datatransport.runtime.time.Clock>, javax.inject.Provider<com.google.android.datatransport.runtime.time.Clock>, javax.inject.Provider<com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore>):com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.create(javax.inject.Provider, javax.inject.Provider, javax.inject.Provider, javax.inject.Provider, javax.inject.Provider, javax.inject.Provider, javax.inject.Provider, javax.inject.Provider, javax.inject.Provider):com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-303291363 < 0) in method: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.newInstance(android.content.Context, com.google.android.datatransport.runtime.backends.BackendRegistry, com.google.android.datatransport.runtime.scheduling.persistence.EventStore, com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler, java.util.concurrent.Executor, com.google.android.datatransport.runtime.synchronization.SynchronizationGuard, com.google.android.datatransport.runtime.time.Clock, com.google.android.datatransport.runtime.time.Clock, com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore):com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-303291363 < 0)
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
    public static com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader newInstance(android.content.Context r0, com.google.android.datatransport.runtime.backends.BackendRegistry r1, com.google.android.datatransport.runtime.scheduling.persistence.EventStore r2, com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler r3, java.util.concurrent.Executor r4, com.google.android.datatransport.runtime.synchronization.SynchronizationGuard r5, com.google.android.datatransport.runtime.time.Clock r6, com.google.android.datatransport.runtime.time.Clock r7, com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore r8) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-303291363 < 0) in method: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.newInstance(android.content.Context, com.google.android.datatransport.runtime.backends.BackendRegistry, com.google.android.datatransport.runtime.scheduling.persistence.EventStore, com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler, java.util.concurrent.Executor, com.google.android.datatransport.runtime.synchronization.SynchronizationGuard, com.google.android.datatransport.runtime.time.Clock, com.google.android.datatransport.runtime.time.Clock, com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore):com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.newInstance(android.content.Context, com.google.android.datatransport.runtime.backends.BackendRegistry, com.google.android.datatransport.runtime.scheduling.persistence.EventStore, com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler, java.util.concurrent.Executor, com.google.android.datatransport.runtime.synchronization.SynchronizationGuard, com.google.android.datatransport.runtime.time.Clock, com.google.android.datatransport.runtime.time.Clock, com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore):com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1452263262 < 0) in method: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.get():com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1452263262 < 0)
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
    @Override // javax.inject.Provider
    public com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader get() {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1452263262 < 0) in method: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.get():com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.get():com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (634429150 > 10664496) in method: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.get():java.lang.Object, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (634429150 > 10664496)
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
    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ java.lang.Object get() {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (634429150 > 10664496) in method: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.get():java.lang.Object, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory.get():java.lang.Object");
    }
}
