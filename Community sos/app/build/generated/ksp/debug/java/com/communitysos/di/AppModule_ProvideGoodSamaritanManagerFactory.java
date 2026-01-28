package com.communitysos.di;

import android.content.Context;
import com.communitysos.data.local.DataStoreManager;
import com.communitysos.nearby.NearbyConnectionsManager;
import com.communitysos.samaritan.GoodSamaritanManager;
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
public final class AppModule_ProvideGoodSamaritanManagerFactory implements Factory<GoodSamaritanManager> {
  private final Provider<Context> contextProvider;

  private final Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider;

  private final Provider<DataStoreManager> dataStoreManagerProvider;

  public AppModule_ProvideGoodSamaritanManagerFactory(Provider<Context> contextProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider,
      Provider<DataStoreManager> dataStoreManagerProvider) {
    this.contextProvider = contextProvider;
    this.nearbyConnectionsManagerProvider = nearbyConnectionsManagerProvider;
    this.dataStoreManagerProvider = dataStoreManagerProvider;
  }

  @Override
  public GoodSamaritanManager get() {
    return provideGoodSamaritanManager(contextProvider.get(), nearbyConnectionsManagerProvider.get(), dataStoreManagerProvider.get());
  }

  public static AppModule_ProvideGoodSamaritanManagerFactory create(
      Provider<Context> contextProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider,
      Provider<DataStoreManager> dataStoreManagerProvider) {
    return new AppModule_ProvideGoodSamaritanManagerFactory(contextProvider, nearbyConnectionsManagerProvider, dataStoreManagerProvider);
  }

  public static GoodSamaritanManager provideGoodSamaritanManager(Context context,
      NearbyConnectionsManager nearbyConnectionsManager, DataStoreManager dataStoreManager) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideGoodSamaritanManager(context, nearbyConnectionsManager, dataStoreManager));
  }
}
