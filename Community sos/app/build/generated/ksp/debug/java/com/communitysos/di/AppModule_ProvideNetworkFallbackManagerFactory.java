package com.communitysos.di;

import android.content.Context;
import com.communitysos.data.local.DataStoreManager;
import com.communitysos.nearby.NearbyConnectionsManager;
import com.communitysos.network.NetworkFallbackManager;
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
public final class AppModule_ProvideNetworkFallbackManagerFactory implements Factory<NetworkFallbackManager> {
  private final Provider<Context> contextProvider;

  private final Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider;

  private final Provider<DataStoreManager> dataStoreManagerProvider;

  public AppModule_ProvideNetworkFallbackManagerFactory(Provider<Context> contextProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider,
      Provider<DataStoreManager> dataStoreManagerProvider) {
    this.contextProvider = contextProvider;
    this.nearbyConnectionsManagerProvider = nearbyConnectionsManagerProvider;
    this.dataStoreManagerProvider = dataStoreManagerProvider;
  }

  @Override
  public NetworkFallbackManager get() {
    return provideNetworkFallbackManager(contextProvider.get(), nearbyConnectionsManagerProvider.get(), dataStoreManagerProvider.get());
  }

  public static AppModule_ProvideNetworkFallbackManagerFactory create(
      Provider<Context> contextProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider,
      Provider<DataStoreManager> dataStoreManagerProvider) {
    return new AppModule_ProvideNetworkFallbackManagerFactory(contextProvider, nearbyConnectionsManagerProvider, dataStoreManagerProvider);
  }

  public static NetworkFallbackManager provideNetworkFallbackManager(Context context,
      NearbyConnectionsManager nearbyConnectionsManager, DataStoreManager dataStoreManager) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNetworkFallbackManager(context, nearbyConnectionsManager, dataStoreManager));
  }
}
