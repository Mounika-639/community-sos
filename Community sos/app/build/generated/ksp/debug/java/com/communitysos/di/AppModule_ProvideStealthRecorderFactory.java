package com.communitysos.di;

import android.content.Context;
import com.communitysos.blackbox.StealthRecorder;
import com.communitysos.nearby.NearbyConnectionsManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class AppModule_ProvideStealthRecorderFactory implements Factory<StealthRecorder> {
  private final Provider<Context> contextProvider;

  private final Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider;

  public AppModule_ProvideStealthRecorderFactory(Provider<Context> contextProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider) {
    this.contextProvider = contextProvider;
    this.nearbyConnectionsManagerProvider = nearbyConnectionsManagerProvider;
  }

  @Override
  public StealthRecorder get() {
    return provideStealthRecorder(contextProvider.get(), nearbyConnectionsManagerProvider.get());
  }

  public static AppModule_ProvideStealthRecorderFactory create(Provider<Context> contextProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider) {
    return new AppModule_ProvideStealthRecorderFactory(contextProvider, nearbyConnectionsManagerProvider);
  }

  public static StealthRecorder provideStealthRecorder(Context context,
      NearbyConnectionsManager nearbyConnectionsManager) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideStealthRecorder(context, nearbyConnectionsManager));
  }
}
