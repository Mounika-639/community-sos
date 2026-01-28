package com.communitysos.blackbox;

import android.content.Context;
import com.communitysos.nearby.NearbyConnectionsManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class StealthRecorder_Factory implements Factory<StealthRecorder> {
  private final Provider<Context> contextProvider;

  private final Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider;

  public StealthRecorder_Factory(Provider<Context> contextProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider) {
    this.contextProvider = contextProvider;
    this.nearbyConnectionsManagerProvider = nearbyConnectionsManagerProvider;
  }

  @Override
  public StealthRecorder get() {
    return newInstance(contextProvider.get(), nearbyConnectionsManagerProvider.get());
  }

  public static StealthRecorder_Factory create(Provider<Context> contextProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider) {
    return new StealthRecorder_Factory(contextProvider, nearbyConnectionsManagerProvider);
  }

  public static StealthRecorder newInstance(Context context,
      NearbyConnectionsManager nearbyConnectionsManager) {
    return new StealthRecorder(context, nearbyConnectionsManager);
  }
}
