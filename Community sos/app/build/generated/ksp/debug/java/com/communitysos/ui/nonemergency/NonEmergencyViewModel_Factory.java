package com.communitysos.ui.nonemergency;

import com.communitysos.data.local.DataStoreManager;
import com.communitysos.location.LocationManager;
import com.communitysos.nearby.NearbyConnectionsManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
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
public final class NonEmergencyViewModel_Factory implements Factory<NonEmergencyViewModel> {
  private final Provider<DataStoreManager> dataStoreManagerProvider;

  private final Provider<LocationManager> locationManagerProvider;

  private final Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider;

  public NonEmergencyViewModel_Factory(Provider<DataStoreManager> dataStoreManagerProvider,
      Provider<LocationManager> locationManagerProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider) {
    this.dataStoreManagerProvider = dataStoreManagerProvider;
    this.locationManagerProvider = locationManagerProvider;
    this.nearbyConnectionsManagerProvider = nearbyConnectionsManagerProvider;
  }

  @Override
  public NonEmergencyViewModel get() {
    return newInstance(dataStoreManagerProvider.get(), locationManagerProvider.get(), nearbyConnectionsManagerProvider.get());
  }

  public static NonEmergencyViewModel_Factory create(
      Provider<DataStoreManager> dataStoreManagerProvider,
      Provider<LocationManager> locationManagerProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider) {
    return new NonEmergencyViewModel_Factory(dataStoreManagerProvider, locationManagerProvider, nearbyConnectionsManagerProvider);
  }

  public static NonEmergencyViewModel newInstance(DataStoreManager dataStoreManager,
      LocationManager locationManager, NearbyConnectionsManager nearbyConnectionsManager) {
    return new NonEmergencyViewModel(dataStoreManager, locationManager, nearbyConnectionsManager);
  }
}
