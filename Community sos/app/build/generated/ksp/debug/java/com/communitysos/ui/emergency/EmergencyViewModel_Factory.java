package com.communitysos.ui.emergency;

import android.content.Context;
import com.communitysos.data.local.DataStoreManager;
import com.communitysos.location.LocationManager;
import com.communitysos.nearby.NearbyConnectionsManager;
import com.communitysos.utils.SirenPlayer;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class EmergencyViewModel_Factory implements Factory<EmergencyViewModel> {
  private final Provider<DataStoreManager> dataStoreManagerProvider;

  private final Provider<LocationManager> locationManagerProvider;

  private final Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider;

  private final Provider<SirenPlayer> sirenPlayerProvider;

  private final Provider<Context> contextProvider;

  public EmergencyViewModel_Factory(Provider<DataStoreManager> dataStoreManagerProvider,
      Provider<LocationManager> locationManagerProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider,
      Provider<SirenPlayer> sirenPlayerProvider, Provider<Context> contextProvider) {
    this.dataStoreManagerProvider = dataStoreManagerProvider;
    this.locationManagerProvider = locationManagerProvider;
    this.nearbyConnectionsManagerProvider = nearbyConnectionsManagerProvider;
    this.sirenPlayerProvider = sirenPlayerProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public EmergencyViewModel get() {
    return newInstance(dataStoreManagerProvider.get(), locationManagerProvider.get(), nearbyConnectionsManagerProvider.get(), sirenPlayerProvider.get(), contextProvider.get());
  }

  public static EmergencyViewModel_Factory create(
      Provider<DataStoreManager> dataStoreManagerProvider,
      Provider<LocationManager> locationManagerProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider,
      Provider<SirenPlayer> sirenPlayerProvider, Provider<Context> contextProvider) {
    return new EmergencyViewModel_Factory(dataStoreManagerProvider, locationManagerProvider, nearbyConnectionsManagerProvider, sirenPlayerProvider, contextProvider);
  }

  public static EmergencyViewModel newInstance(DataStoreManager dataStoreManager,
      LocationManager locationManager, NearbyConnectionsManager nearbyConnectionsManager,
      SirenPlayer sirenPlayer, Context context) {
    return new EmergencyViewModel(dataStoreManager, locationManager, nearbyConnectionsManager, sirenPlayer, context);
  }
}
