package com.communitysos.network;

import android.content.Context;
import com.communitysos.data.local.DataStoreManager;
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
public final class NetworkFallbackManager_Factory implements Factory<NetworkFallbackManager> {
  private final Provider<Context> contextProvider;

  private final Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider;

  private final Provider<DataStoreManager> dataStoreManagerProvider;

  public NetworkFallbackManager_Factory(Provider<Context> contextProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider,
      Provider<DataStoreManager> dataStoreManagerProvider) {
    this.contextProvider = contextProvider;
    this.nearbyConnectionsManagerProvider = nearbyConnectionsManagerProvider;
    this.dataStoreManagerProvider = dataStoreManagerProvider;
  }

  @Override
  public NetworkFallbackManager get() {
    return newInstance(contextProvider.get(), nearbyConnectionsManagerProvider.get(), dataStoreManagerProvider.get());
  }

  public static NetworkFallbackManager_Factory create(Provider<Context> contextProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider,
      Provider<DataStoreManager> dataStoreManagerProvider) {
    return new NetworkFallbackManager_Factory(contextProvider, nearbyConnectionsManagerProvider, dataStoreManagerProvider);
  }

  public static NetworkFallbackManager newInstance(Context context,
      NearbyConnectionsManager nearbyConnectionsManager, DataStoreManager dataStoreManager) {
    return new NetworkFallbackManager(context, nearbyConnectionsManager, dataStoreManager);
  }
}
