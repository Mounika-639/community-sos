package com.communitysos.ui.main;

import com.communitysos.data.local.DataStoreManager;
import com.communitysos.location.LocationManager;
import com.communitysos.nearby.NearbyConnectionsManager;
import com.communitysos.notification.NotificationHelper;
import com.communitysos.utils.ShakeDetector;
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
public final class MainViewModel_Factory implements Factory<MainViewModel> {
  private final Provider<DataStoreManager> dataStoreManagerProvider;

  private final Provider<LocationManager> locationManagerProvider;

  private final Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider;

  private final Provider<NotificationHelper> notificationHelperProvider;

  private final Provider<ShakeDetector> shakeDetectorProvider;

  public MainViewModel_Factory(Provider<DataStoreManager> dataStoreManagerProvider,
      Provider<LocationManager> locationManagerProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider,
      Provider<NotificationHelper> notificationHelperProvider,
      Provider<ShakeDetector> shakeDetectorProvider) {
    this.dataStoreManagerProvider = dataStoreManagerProvider;
    this.locationManagerProvider = locationManagerProvider;
    this.nearbyConnectionsManagerProvider = nearbyConnectionsManagerProvider;
    this.notificationHelperProvider = notificationHelperProvider;
    this.shakeDetectorProvider = shakeDetectorProvider;
  }

  @Override
  public MainViewModel get() {
    return newInstance(dataStoreManagerProvider.get(), locationManagerProvider.get(), nearbyConnectionsManagerProvider.get(), notificationHelperProvider.get(), shakeDetectorProvider.get());
  }

  public static MainViewModel_Factory create(Provider<DataStoreManager> dataStoreManagerProvider,
      Provider<LocationManager> locationManagerProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider,
      Provider<NotificationHelper> notificationHelperProvider,
      Provider<ShakeDetector> shakeDetectorProvider) {
    return new MainViewModel_Factory(dataStoreManagerProvider, locationManagerProvider, nearbyConnectionsManagerProvider, notificationHelperProvider, shakeDetectorProvider);
  }

  public static MainViewModel newInstance(DataStoreManager dataStoreManager,
      LocationManager locationManager, NearbyConnectionsManager nearbyConnectionsManager,
      NotificationHelper notificationHelper, ShakeDetector shakeDetector) {
    return new MainViewModel(dataStoreManager, locationManager, nearbyConnectionsManager, notificationHelper, shakeDetector);
  }
}
