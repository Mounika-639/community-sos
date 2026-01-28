package com.communitysos.di;

import android.content.Context;
import com.communitysos.nearby.NearbyConnectionsManager;
import com.communitysos.relay.MeshRelayManager;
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
public final class AppModule_ProvideMeshRelayManagerFactory implements Factory<MeshRelayManager> {
  private final Provider<Context> contextProvider;

  private final Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider;

  public AppModule_ProvideMeshRelayManagerFactory(Provider<Context> contextProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider) {
    this.contextProvider = contextProvider;
    this.nearbyConnectionsManagerProvider = nearbyConnectionsManagerProvider;
  }

  @Override
  public MeshRelayManager get() {
    return provideMeshRelayManager(contextProvider.get(), nearbyConnectionsManagerProvider.get());
  }

  public static AppModule_ProvideMeshRelayManagerFactory create(Provider<Context> contextProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider) {
    return new AppModule_ProvideMeshRelayManagerFactory(contextProvider, nearbyConnectionsManagerProvider);
  }

  public static MeshRelayManager provideMeshRelayManager(Context context,
      NearbyConnectionsManager nearbyConnectionsManager) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideMeshRelayManager(context, nearbyConnectionsManager));
  }
}
